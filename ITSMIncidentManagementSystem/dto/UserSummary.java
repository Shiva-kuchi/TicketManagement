package com.shiva.ITSMIncidentManagementSystem.dto;

public class UserSummary {

	private Long userId;
	private String userName;

	public UserSummary() {

	}

	public UserSummary(Long userId, String userName) {
		super();
		this.userId = userId;
		this.userName = userName;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
}
