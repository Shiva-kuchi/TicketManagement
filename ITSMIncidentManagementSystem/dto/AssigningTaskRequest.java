package com.shiva.ITSMIncidentManagementSystem.dto;

public class AssigningTaskRequest {

	private Long incidentId;
	private Long assigneeUserId;
	private Long assignedByUserId;
	private String reason;

	public AssigningTaskRequest() {

	}

	public AssigningTaskRequest(Long incidentId, Long assigneeUserId, Long assignedByUserId, String reason) {
		super();
		this.incidentId = incidentId;
		this.assigneeUserId = assigneeUserId;
		this.assignedByUserId = assignedByUserId;
		this.reason = reason;
	}

	public Long getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(Long incidentId) {
		this.incidentId = incidentId;
	}

	public Long getAssigneeUserId() {
		return assigneeUserId;
	}

	public void setAssigneeUserId(Long assigneeUserId) {
		this.assigneeUserId = assigneeUserId;
	}

	public Long getAssignedByUserId() {
		return assignedByUserId;
	}

	public void setAssignedByUserId(Long assignedByUserId) {
		this.assignedByUserId = assignedByUserId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

}
