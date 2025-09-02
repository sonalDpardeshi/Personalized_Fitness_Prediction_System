package com.example.demo.repository;

import java.util.*;
import com.example.demo.model.*;

public interface AdminRepository {

	public boolean validateAdmin(String username, String password);
	
	public boolean resetAdminCredentials(Admin admin);
	
	public boolean addWorkouts(Workout workout);

	public List<Workout> viewWorkouts();
	
	public List<Intensity> viewIntensity();

	public boolean add(WorkoutCaloriesRelation workoutcalories);

	public List<WorkoutCaloriesRelation> view();

	public boolean update(WorkoutCaloriesRelation workoutcalories, Integer recordid);

	public List<User> viewUsers();
	
	public boolean suggest(Integer userid);

	public WorkoutCaloriesRelation getworkoutcalbyid(Integer recordid);

	public boolean updateUserStatus(Integer userid, Integer status);
	
	public List getrequesteduser();

}