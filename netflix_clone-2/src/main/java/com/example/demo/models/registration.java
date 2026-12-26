package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class registration {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Size(min = 6, max = 15)
	private String first_name;
	@Size(min = 6, max = 40)
	private String last_name;
	@Size(min = 9, max = 15)
	@Pattern(regexp = "")
	private String username;
	@Size(min = 9, max = 15)
	@Pattern(regexp = "")
	private String password;
	private Boolean gender;
	@Min(10)
	@Max(12)
	private Long mobilenumber;
	@Email
	private String email;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLast_name() {
		return last_name;
	}
	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Boolean getGender() {
		return gender;
	}
	public void setGender(Boolean gender) {
		this.gender = gender;
	}
	public Long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(Long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public registration(Integer id, @Size(min = 6, max = 15) String first_name,
			@Size(min = 6, max = 40) String last_name, @Size(min = 9, max = 15) @Pattern(regexp = "") String username,
			@Size(min = 9, max = 15) @Pattern(regexp = "") String password, Boolean gender, @Min(10) Long mobilenumber,
			@Email String email) {
		super();
		this.id = id;
		this.first_name = first_name;
		this.last_name = last_name;
		this.username = username;
		this.password = password;
		this.gender = gender;
		this.mobilenumber = mobilenumber;
		this.email = email;
	}
	public registration() {
		super();
		// TODO Auto-generated constructor stub
	}
}
