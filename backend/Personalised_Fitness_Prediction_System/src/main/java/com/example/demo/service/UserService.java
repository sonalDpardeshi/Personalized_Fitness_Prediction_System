package com.example.demo.service;

import java.io.*;
import java.util.*;
import com.example.demo.model.*;

public interface UserService {

public boolean add(User user);//Register

public boolean validate(String username, String password);//Validate At Login

public boolean updateUser(int id,User user);//Profile update

public User getUserByEmail(String email);// for search user by email

public boolean fetch(UserWorkoutData userworkout);

public boolean addPath(int userid, File f);//add csv file  into db

public String readHistory(int userid);//view csv file of history

public double totalcount(int userid);//total calories burned

public String requestforplan(int userid) throws Exception;

public String viewSuggestedPlan(Integer userid)throws IOException;// see recomended plan

}