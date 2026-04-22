package com.shiva.ITSMIncidentManagementSystem.service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.ITSMIncidentManagementSystem.dto.CreateIncidentRequest;
import com.shiva.ITSMIncidentManagementSystem.dto.IncidentResponse;
import com.shiva.ITSMIncidentManagementSystem.entity.Incident;
import com.shiva.ITSMIncidentManagementSystem.entity.IncidentStatusHistory;
import com.shiva.ITSMIncidentManagementSystem.entity.User;
import com.shiva.ITSMIncidentManagementSystem.exception.AppException;
import com.shiva.ITSMIncidentManagementSystem.exception.ErrorCode;
import com.shiva.ITSMIncidentManagementSystem.exception.PriorityNotFoundException;
import com.shiva.ITSMIncidentManagementSystem.exception.UserNotFoundException;
import com.shiva.ITSMIncidentManagementSystem.repository.IncidentRepository;
import com.shiva.ITSMIncidentManagementSystem.repository.IncidentStatusHistoryRepository;
import com.shiva.ITSMIncidentManagementSystem.repository.UserRepository;
import com.shiva.ITSMIncidentManagementSystem.support.Priority;
import com.shiva.ITSMIncidentManagementSystem.support.ServiceConstants;
import com.shiva.ITSMIncidentManagementSystem.support.SlaPolicyResolver;

@Service
public class IncidentServiceImplementation implements IncidentService {

	@Autowired
	private IncidentRepository incidentResp;
	@Autowired
	private UserRepository userResp;
	@Autowired
	IncidentStatusHistoryRepository incidentStatusResp;

	@Autowired
	ModelMapper modelMapper;

	private User user = null;

	@Override
	public IncidentResponse createIncident(CreateIncidentRequest request) {

		if (validateCreateIncident(request)) {
			IncidentResponse incidentRes = null;
			IncidentStatusHistory incidentHistory = new IncidentStatusHistory();
			Incident incident = new Incident();
			incident.setTitle(request.getTitle());
			incident.setDescription(request.getDescription());
			incident.setPriority(request.getPriority().toUpperCase());
			incident.setStatus(ServiceConstants.CREATED);
			incident.setReferenceNumber(request.getReferenceNumber());
			incident.setReportedBy(user);
			Timestamp slaDeadline = SlaPolicyResolver.resolveDeadline(request.getPriority());
			incident.setSlaDeadLine(slaDeadline);

			incident.setCreatedAt(new Timestamp(System.currentTimeMillis()));

			Incident inc = incidentResp.save(incident);
			incidentHistory.setChangedAt(new Timestamp(System.currentTimeMillis()));
			incidentHistory.setIncident(incident);
			incidentHistory.setChangedBy(user.getId());
			incidentHistory.setOldStatus(null);
			incidentHistory.setNewStatus(incident.getStatus());
			incidentHistory.setComment(incident.getDescription());
			incidentStatusResp.save(incidentHistory);
			incidentRes = new IncidentResponse();
			incidentRes.setTitle(inc.getTitle());
			incidentRes.setDescription(inc.getDescription());
			incidentRes.setReferenceNumber(inc.getReferenceNumber());
			incidentRes.setPriority(inc.getPriority());
			incidentRes.setReportedBy(inc.getId());
			incidentRes.setSlaDeadline(inc.getSlaDeadLine());
			incidentRes.setStatus(inc.getStatus());
			incidentRes.setStatusMessge(ServiceConstants.SUCCESS);
			return incidentRes;
		}
		return null;
	}

	public boolean validateCreateIncident(CreateIncidentRequest request) {

		user = userResp.findById(request.getReportedBy());
		if (user == null) {
			throw new AppException(ErrorCode.USER_NOT_FOUND, request.getReportedBy());
		}
		if (!Priority.isValid(request.getPriority())) {
			throw new PriorityNotFoundException("Invalid priority. Allowed values: " + Priority.getAllowedPriorities());
		}
		if (!user.getRole().equalsIgnoreCase(ServiceConstants.REPORTER)) {
			throw new UserNotFoundException("user doesn't have access to create incident" + user.getUserName());
		}
		return true;

	}

	@Override
	public List<IncidentResponse> getAllIncident() {
		List<Incident> incidentList = incidentResp.findAll();
		List<IncidentResponse> list = new ArrayList<IncidentResponse>();
		if (incidentList != null && incidentList.size() > 0) {
			for (int i = 0; i < incidentList.size(); i++) {
				IncidentResponse incident = new IncidentResponse();
				Incident ind = incidentList.get(i);
				incident.setDescription(ind.getDescription());
				incident.setPriority(ind.getPriority());
				incident.setStatus(ind.getStatus());
				incident.setSlaDeadline(ind.getSlaDeadLine());
				incident.setTitle(ind.getTitle());
				incident.setReportedBy(ind.getReportedBy().getId());
				list.add(incident);

			}
		}
		return list;
	}

	@Override
	public IncidentResponse getIncident(Long id) {
		Incident ind = incidentResp.findById(id);
		if (ind != null) {
			IncidentResponse incident = new IncidentResponse();
			incident.setDescription(ind.getDescription());
			incident.setPriority(ind.getPriority());
			incident.setStatus(ind.getStatus());
			incident.setSlaDeadline(ind.getSlaDeadLine());
			incident.setTitle(ind.getTitle());
			incident.setReportedBy(ind.getReportedBy().getId());
			return incident;
		}
		return null;
	}
   
	
}
