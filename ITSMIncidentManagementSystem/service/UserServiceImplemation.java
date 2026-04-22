package com.shiva.ITSMIncidentManagementSystem.service;

import java.sql.Timestamp;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.CreateUserRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.UserResponse;
import com.shiva.ITSMIncidentManagementSystem.entity.User;
import com.shiva.ITSMIncidentManagementSystem.exception.AppException;
import com.shiva.ITSMIncidentManagementSystem.exception.ErrorCode;
import com.shiva.ITSMIncidentManagementSystem.repository.UserRepository;
import com.shiva.ITSMIncidentManagementSystem.support.Role;

@Service
public class UserServiceImplemation implements UserService {

	@Autowired
	UserRepository userResp;
	@Autowired
	ModelMapper modelMapper;

	@Override
	public UserResponse createUser(CreateUserRequest request) {
		if (Role.validateRole(request.getRole())) {
			User user = modelMapper.map(request, User.class);
			user.setRole(request.getRole());
			user.setCreatedAt(new Timestamp(System.currentTimeMillis()));
			user.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
			User savedUser = userResp.save(user);
			return modelMapper.map(savedUser, UserResponse.class);
		}
		return null;

	}

	@Override
	public UserResponse getUserById(Long id) {

		User user = userResp.findById(id);
		if (user != null) {
			return modelMapper.map(user, UserResponse.class);
		}
		throw new AppException(ErrorCode.USER_NOT_FOUND, id);

	}

	@Override
	public List<UserResponse> getAllUsers() {
		List<User> userList = userResp.findAll();
		return userList.stream().map(user -> modelMapper.map(user, UserResponse.class)).toList();
	}

}
