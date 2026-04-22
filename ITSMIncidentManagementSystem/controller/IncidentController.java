package com.shiva.ITSMIncidentManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskResponse;
import com.shiva.ITSMIncidentManagementSystem.dto.CreateIncidentRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.IncidentResponse;
import com.shiva.ITSMIncidentManagementSystem.service.AssignTaskService;
import com.shiva.ITSMIncidentManagementSystem.service.IncidentService;

@RestController
public class IncidentController {

	@Autowired
	private IncidentService incidentService;

	@Autowired
	private AssignTaskService assignTaskService;

	@PostMapping("/createIncident")
	public ResponseEntity<IncidentResponse> createIncident(@RequestBody CreateIncidentRequest request) {
		return new ResponseEntity<IncidentResponse>(incidentService.createIncident(request), HttpStatus.CREATED);
	}

	@PostMapping("/assginingTask")
	public ResponseEntity<AssigningTaskResponse> assginingTask(@RequestBody AssigningTaskRequest request) {
		return new ResponseEntity<AssigningTaskResponse>(assignTaskService.assigningTask(request), HttpStatus.CREATED);
	}
	
	@GetMapping("/getAllIncident")		
	public ResponseEntity<List<IncidentResponse>> getAllIncident()
	{
		return new ResponseEntity<List<IncidentResponse>>(incidentService.getAllIncident(),HttpStatus.OK);
	}
	
	@GetMapping("/getIncident/{id}")
	public ResponseEntity<IncidentResponse> getIncident(@PathVariable Long id)	
	{
		return new ResponseEntity<IncidentResponse>(incidentService.getIncident(id), HttpStatus.OK);
	}
}
