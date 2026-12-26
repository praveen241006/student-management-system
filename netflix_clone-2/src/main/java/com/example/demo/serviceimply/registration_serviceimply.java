package com.example.demo.serviceimply;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.registration;
import com.example.demo.repository.registration_repository;
import com.example.demo.service.registration_service;

@Service
public class registration_serviceimply implements registration_service {
	final registration_repository repo;

	registration_serviceimply(registration_repository repo) {
		this.repo = repo;
	}
	
	@Override
	public String registration(registration r) {
		repo.save(r);
		return "Successfully Registered";
	}

	@Override
	public String registrations(List<registration> rs) {
		repo.saveAll(rs);
		return "Registrations Completed";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "id " + id + "details Successfully Deleted";
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Email " + email + "details Successfully Deleted";
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Mobile_Number " + mobilenumber + "details Successfully Deleted";
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Username " + username + "details Successfully Deleted";
	}

	@Override
	public Optional<registration> registrationdatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public registration registrationdatabyusername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public registration registrationdatabyemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public registration registrationdatabymobilenumber(Long mobilenumber) {
		return repo.findByMobilenumber(mobilenumber);
	}
	
	@Override
	public List<registration> getAllData() {
		return repo.findAll();
	}

	@Override
	public String updatebyid(Integer id) {
		
		return null;
	}

	@Override
	public String updatebyemail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updatebymobilenumber(Long mobilenumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updatebyusername(String username) {
		// TODO Auto-generated method stub
		return null;
	}

}
