package com.shiva.ITSMIncidentManagementSystem.service;

import java.sql.Timestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.AssigningTaskResponse;
import com.shiva.ITSMIncidentManagementSystem.dto.UserSummary;
import com.shiva.ITSMIncidentManagementSystem.entity.Incident;
import com.shiva.ITSMIncidentManagementSystem.entity.IncidentStatusHistory;
import com.shiva.ITSMIncidentManagementSystem.entity.User;
import com.shiva.ITSMIncidentManagementSystem.exception.RoleNotFoundException;
import com.shiva.ITSMIncidentManagementSystem.repository.IncidentRepository;
import com.shiva.ITSMIncidentManagementSystem.repository.IncidentStatusHistoryRepository;
import com.shiva.ITSMIncidentManagementSystem.repository.UserRepository;
import com.shiva.ITSMIncidentManagementSystem.support.Role;
import com.shiva.ITSMIncidentManagementSystem.support.ServiceConstants;

@Service
public class AssigningTasksServiceImplementation implements AssignTaskService {

	@Autowired
	private UserRepository userResp;
	@Autowired
	private IncidentRepository incidentResp;
	private Incident incident = null;
	private User user = null;
	private User assignUser = null;
	@Autowired
	private IncidentStatusHistoryRepository incidentHistoryResp = null;

	@Override
	public AssigningTaskResponse assigningTask(AssigningTaskRequest request) {
		AssigningTaskResponse taskResp = new AssigningTaskResponse();
		IncidentStatusHistory incidentHistory = new IncidentStatusHistory();
		if (validateRequest(request)) {
			incident.setAssignedTo(assignUser);
			incident.setStatus(ServiceConstants.ASSIGNED);
			incident.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
			taskResp.setIncidentId(incident.getId());
			taskResp.setStatus(incident.getStatus());
			UserSummary assinedby = new UserSummary();
			assinedby.setUserId(user.getId());
			assinedby.setUserName(user.getUserName());
			taskResp.setAssignedByDetails(assinedby);
			UserSummary assinedTo = new UserSummary();
			assinedTo.setUserId(assignUser.getId());
			assinedTo.setUserName(assignUser.getUserName());
			taskResp.setAssignedToDetails(assinedTo);
			taskResp.setAssignedAt(new Timestamp(System.currentTimeMillis()));
			taskResp.setRespStatus(ServiceConstants.SUCCESS);
			incidentResp.save(incident);
			incidentHistory.setChangedAt(new Timestamp(System.currentTimeMillis()));
			incidentHistory.setIncident(incident);
			incidentHistory.setChangedBy(user.getId());
			incidentHistory.setOldStatus(incidentHistory.getNewStatus());
			incidentHistory.setNewStatus(incident.getStatus());
			incidentHistory.setComment(incident.getDescription());
			incidentHistoryResp.save(incidentHistory);
		}

		return taskResp;
	}

	public boolean validateRequest(AssigningTaskRequest request) {
		incident = incidentResp.findById(request.getIncidentId());
		user = userResp.findById(request.getAssignedByUserId());
		assignUser = userResp.findById(request.getAssigneeUserId());
		if (incident == null || user == null || assignUser == null) {
			throw new RuntimeException("Incident Not Found " + incident + "User Not Found " + user);
		}
		if (!Role.canAssignTicket(user.getRole())) {
			throw new RoleNotFoundException("You are not authorized to assign this ticket.");
		}
		return true;
	}

}
