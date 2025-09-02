package com.example.demo.service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.*;
import com.example.demo.repository.*;

@Service("adminservice")
public class AdminServiceImpl implements AdminService {

	@Autowired
	AdminRepository adminrepo;
	
	@Override
	public boolean validateAdmin(String username, String password) {
		return adminrepo.validateAdmin(username,password);
	}
	@Override
	public boolean resetAdminCredentials(Admin admin) {
		return adminrepo.resetAdminCredentials(admin);
	}
	
	@Override
	public boolean addWorkouts(Workout workout) {
		return adminrepo.addWorkouts(workout);
	}
	@Override
	public List<Workout> viewWorkouts() {
		return adminrepo.viewWorkouts();
	}
	
	@Override
	public List<Intensity> viewIntensity() {
		return adminrepo.viewIntensity();
	}
	
	@Override
	public boolean add(WorkoutCaloriesRelation workoutcalories) {
		return adminrepo.add(workoutcalories);
	}
	@Override
	public List<WorkoutCaloriesRelation> view() {
		return adminrepo.view();
	}
	@Override
	public boolean update(WorkoutCaloriesRelation workoutcalories, Integer recordid) {
		return adminrepo.update(workoutcalories,recordid);
	}
	
	@Override
	public List<User> viewUsers() {
		return adminrepo.viewUsers();
	}
	
	@Override
	public boolean suggest(Integer userid) {
		return adminrepo.suggest(userid);
	}
	
	@Override
	public WorkoutCaloriesRelation getworkoutcalbyrid(Integer recordid) {
		return adminrepo.getworkoutcalbyid(recordid);
	
	}
	
	@Override
	public boolean updateUserStatus(Integer userid, Integer status) {
			// TODO Auto-generated method stub
			return adminrepo.updateUserStatus(userid,status);
	}
		
	@Override
	public List getrequesteduser() {
			return adminrepo.getrequesteduser();
	}

}