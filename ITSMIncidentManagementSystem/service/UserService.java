package com.shiva.ITSMIncidentManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.CreateUserRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.UserResponse;

@Service
public interface UserService {

	UserResponse createUser(CreateUserRequest request);

	UserResponse getUserById(Long id);

	List<UserResponse> getAllUsers();
}
