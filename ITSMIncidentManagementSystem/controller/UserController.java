package com.shiva.ITSMIncidentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shiva.ITSMIncidentManagementSystem.dto.CreateUserRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.UserResponse;
import com.shiva.ITSMIncidentManagementSystem.exception.UserNotFoundException;
import com.shiva.ITSMIncidentManagementSystem.service.UserService;
import com.shiva.ITSMIncidentManagementSystem.util.ValidationUtils;

@RestController
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/createUser")
	public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
		if (ValidationUtils.isEmptyString(request.getUserName())) {
			throw new UserNotFoundException("Input user parameter is mandatory");
		}
		return new ResponseEntity<UserResponse>(userService.createUser(request), HttpStatus.CREATED);
	}

	@GetMapping("/getUsers")
	public List<UserResponse> getUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/getUsers/{id}")
	public UserResponse getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}

}
