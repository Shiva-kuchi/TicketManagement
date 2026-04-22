package com.shiva.ITSMIncidentManagementSystem.dto;

import com.shiva.ITSMIncidentManagementSystem.support.Role;

public class UserResponse {
	private Long id;
	private String userName;
	private String email;
	private String role;

	public UserResponse() {

	}

	public UserResponse(Long id, String username, String email, String role) {
		super();
		this.id = id;
		this.userName = username;
		this.email = email;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return userName;
	}

	public void setUsername(String username) {
		this.userName = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
