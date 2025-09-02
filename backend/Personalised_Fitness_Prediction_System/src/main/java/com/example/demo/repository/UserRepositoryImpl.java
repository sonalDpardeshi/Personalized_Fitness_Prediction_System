package com.example.demo.repository;

import java.io.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.demo.model.*;

@Repository("userrepo")
public class UserRepositoryImpl implements UserRepository {

	@Autowired
	JdbcTemplate template;

	List<User> list = null;

	@Override
	public boolean add(User user) {
		int value = template.update("INSERT INTO user (name ,email,password,height,weight,status) VALUES (?,?,?,?,?,?)",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, user.getName());
						ps.setString(2, user.getEmail());
						ps.setString(3, user.getPassword());
						ps.setDouble(4, user.getHeight());
						ps.setDouble(5, user.getWeight());
						ps.setString(6, "Pending");
					}
				});
		return value > 0 ? true : false;
	}

//	validate user
	@Override
	public boolean validate(String username, String password) {
		PreparedStatementSetter pstmt = new PreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, username);
				ps.setString(2, password);
				ps.setString(3, "Approve");
			}
		};

		RowMapper row = new RowMapper() {
			@Override
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return null;
			}
		};
		int value = template.query("select * from user where email=? and password=? and status=?", pstmt, row).size();

		return value > 0 ? true : false;
	}

	@Override
	public boolean updateUser(int id, User user) {
		int value = template.update(
				"UPDATE user SET name = ?,email=?, password = ?, height = ?, weight = ? WHERE userid = ?",
				new PreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, user.getName());
						ps.setString(2, user.getEmail());
						ps.setString(3, user.getPassword());
						ps.setDouble(4, user.getHeight());
						ps.setDouble(5, user.getWeight());
						ps.setInt(6, id);
					}
				});

		return value > 0;
	}

@Override
public User getUserByEmail(String email) {
		String qry = "select * from User where email=?";
//		User u= template.queryForObject(qry, new BeanPropertyRowMapper<>(User.class), email);
		User u=template.queryForObject(qry, new Object[] {email}, new BeanPropertyRowMapper<>(User.class));
		return u;
		
}

@Override
public boolean fetch(UserWorkoutData userworkout) {
		List value = template.query("select userid from user where userid=?", new Object[] { userworkout.getUserid() },
				new RowMapper() {
					@Override
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						User u = new User();
						u.setUserid(rs.getInt(1));
						return u;
					}
				});

		if (value.size() == 0) {
			System.out.println("Record is not present");
			return false;
		}
		int userId = userworkout.getUserid();
		int duration = userworkout.getDuration();
		double calories = 0;

 List<UserWorkoutData> list = template.query("select * from workoutcaloriesrelation where workout_type_id=? and intensityid=?",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setInt(1, userworkout.getWorkout_type_id());
						ps.setInt(2, userworkout.getIntensityid());
					}
				}, new RowMapper() {

					@Override
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						UserWorkoutData uwdata = new UserWorkoutData();
						uwdata.setUserid(userId);
						uwdata.setWorkout_type_id(rs.getInt(2));
						uwdata.setIntensityid(rs.getInt(3));
						uwdata.setDuration(duration);

						int d = rs.getInt(4);// duration from dataset
						double cal = rs.getDouble(5);

//			predicting calories logic
				uwdata.setCalories_burn((duration * cal) / d);

						return uwdata;
					}
				});
		list.forEach(e -> userworkout.setCalories_burn(e.getCalories_burn()));

		return list.size() > 0 ? true : false;
}

//adding csv file name in db
@Override
public boolean addpath(int userid, File f) {
//	System.out.println(f.getAbsoluteFile());
	Integer val = template.queryForObject("select count(*) from userhistory where userid=?",new Object[] { userid }, Integer.class);
	int v = 0;
	if (val > 0) {
		v = template.update("update userhistory set filepath=? where userid=?",new Object[] { f.getAbsolutePath(), userid });
		if (v > 0) {
			System.out.println("csv updated in userhistory table");
		} else {
			System.out.println("csv not updated in userhistory table");
		}
	} else {
		v = template.update("insert into userhistory values('0',?,?)",new Object[] { userid, f.getAbsolutePath() });

		if (v > 0) {
			System.out.println("new csv created in userhistory table  ");
		}
	}
	return v > 0 ? true : false;
}

//	read user workout history
	@Override
	public String readHistory(int userid) {

		String filename = "src\\main\\resources\\static\\csvfile\\user_"+ userid + ".csv";

		File f = new File(filename);
		if (!f.exists()) {
			return "file not found";
		}

		String str = "";
		StringBuilder sb = new StringBuilder();
		try (BufferedReader br = new BufferedReader(new FileReader(f))) {
			while ((str = br.readLine()) != null) {
				sb.append(str).append("\n");
			}
		} catch (Exception e) {

		}
		System.out.println("reading csv file: " + sb.toString());
		return sb.toString();
	}

// calories burn
	@Override
	public double totalCount(int userid) {
		String filename = "src\\main\\resources\\static\\csvfile\\user_" + userid + ".csv";
		String str = "";
		File f = new File(filename);
		double total = 0;
		if (f.exists()) {
			try (BufferedReader br = new BufferedReader(new FileReader(f))) {
				while ((str = br.readLine()) != null) {
					String s[] = str.split(",");
					total += Double.parseDouble(s[s.length - 1]);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return total;
	}

	@Override
	public String requestforplan(int userid) throws Exception {

		String filename = "src\\main\\resources\\static\\csvfile\\user_" + userid + ".csv";
//		System.out.println("File path for download in repo: " + filename);
		int count = 0;
		File f = new File(filename);
		if (!f.exists()) {
			return "User not Perform any workout";
		}

		String str = "";
		StringBuilder sb = new StringBuilder();
		try (BufferedReader br = new BufferedReader(new FileReader(f))) {
			while ((str = br.readLine()) != null) {
				count++;
			}
			if (count < 1) {
				return "You are not eligible for plan";
			} else {
				 int value = template.update(
			                "INSERT INTO plan_request (userid, status, requested_at) VALUES (?, ?, ?)",
			                new PreparedStatementSetter() {
			                    @Override
			                    public void setValues(PreparedStatement ps) throws SQLException {
			                        ps.setInt(1, userid);
			                        ps.setString(2, "Requested");
			                        ps.setTimestamp(3, java.sql.Timestamp.valueOf(LocalDateTime.now()));
			                    }
			                }
			            );
				 if (value > 0) {
		                return "Plan request submitted successfully.";
		            } else {
		                return "Failed to submit request.";
		            }
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		        throw new Exception("An error occurred while requesting the plan.");
		    }
	}
	
//view suggested plan
@Override
public String viewSuggestedPlan(Integer userid) throws IOException {
		String filename = "src\\main\\resources\\static\\plans\\suggested_plan_user_" + userid + ".txt";
		File file = new File(filename);
		StringBuilder content = new StringBuilder();

		if (file.exists()) {
			try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
				String line;
				while ((line = reader.readLine()) != null) {
					content.append(line).append("\n");
				}
			}
			return content.toString();
		} else {
			return "Suggested plan not found for user ID: " + userid;
		}
	}

}