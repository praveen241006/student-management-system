package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
	public String registration(registration r);
	public String registrations(List<registration> rs);
	
	// deletion methods
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebymobilenumber(Long mobilenumber);
	public String deletebyusername(String username);
	
	// methods for fetching the data from table
	public Optional<registration> registrationdatabyid(Integer id);
	public registration registrationdatabyusername(String username);
	public registration registrationdatabyemail(String email);
	public registration registrationdatabymobilenumber(Long mobilenumber);
	
	public List<registration> getAllData();
	
	// updation methods
	public String updatebyid(Integer id);
	public String updatebyemail(String email);
	public String updatebymobilenumber(Long mobilenumber);
	public String updatebyusername(String username);
	
	//
}