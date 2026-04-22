package com.shiva.ITSMIncidentManagementSystem.dto;

import java.sql.Timestamp;
import java.util.List;

import com.shiva.ITSMIncidentManagementSystem.support.Status;

public class AssigningTaskResponse {

	private Long incidentId;
	private String status;
	private Timestamp assignedAt;
	private UserSummary assignedByDetails;
	private UserSummary assignedToDetails;

	private String respStatus;

	public AssigningTaskResponse() {

	}

	public AssigningTaskResponse(Long incidentId, String status, Timestamp assignedAt, UserSummary assignedDetails,
			UserSummary assignedToDetails, String respStatus) {
		super();
		this.incidentId = incidentId;
		this.status = status;
		this.assignedAt = assignedAt;
		this.assignedByDetails = assignedDetails;
		this.assignedToDetails = assignedToDetails;
		this.respStatus = respStatus;
	}

	public String getRespStatus() {
		return respStatus;
	}

	public void setRespStatus(String respStatus) {
		this.respStatus = respStatus;
	}

	public Long getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(Long incidentId) {
		this.incidentId = incidentId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getAssignedAt() {
		return assignedAt;
	}

	public void setAssignedAt(Timestamp assignedAt) {
		this.assignedAt = assignedAt;
	}

	public UserSummary getAssignedByDetails() {
		return assignedByDetails;
	}

	public void setAssignedByDetails(UserSummary assignedByDetails) {
		this.assignedByDetails = assignedByDetails;
	}

	public UserSummary getAssignedToDetails() {
		return assignedToDetails;
	}

	public void setAssignedToDetails(UserSummary assignedToDetails) {
		this.assignedToDetails = assignedToDetails;
	}

}
