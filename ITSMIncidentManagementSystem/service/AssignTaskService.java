package com.shiva.ITSMIncidentManagementSystem.service;

import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskResponse;

@Service
public interface AssignTaskService {
	AssigningTaskResponse assigningTask(AssigningTaskRequest request);
}
