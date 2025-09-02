package com.example.demo.repository;

import java.io.*;
import java.util.*;
import com.example.demo.model.*;

public interface UserRepository {

	public boolean add(User user);

	public boolean validate(String username, String password);
	
	public boolean updateUser(int id,User user);

	public User getUserByEmail(String email);

	public boolean fetch(UserWorkoutData userworkout);

	public boolean addpath(int userid, File f);
	
	public String readHistory(int userid);

	public double totalCount(int userid);

	public String requestforplan(int userid) throws Exception;

	public String viewSuggestedPlan(Integer userid)throws IOException;   
}