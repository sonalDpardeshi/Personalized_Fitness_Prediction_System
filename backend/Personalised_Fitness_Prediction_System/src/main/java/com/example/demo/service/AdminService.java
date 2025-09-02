package com.example.demo.service;

import java.util.List;

import com.example.demo.model.*;

public interface AdminService {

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
	
	public WorkoutCaloriesRelation getworkoutcalbyrid(Integer recordid);
	
	public boolean updateUserStatus(Integer userid, Integer status);

	public List getrequesteduser();
	
}