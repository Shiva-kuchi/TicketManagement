package com.shiva.ITSMIncidentManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.CreateIncidentRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.IncidentResponse;
import com.shiva.ITSMIncidentManagementSystem.dto.UserResponse;
import com.shiva.ITSMIncidentManagementSystem.entity.User;

@Service
public interface IncidentService {
	
	IncidentResponse createIncident(CreateIncidentRequest request);
	List<IncidentResponse> getAllIncident();
	IncidentResponse getIncident(Long id);

}
