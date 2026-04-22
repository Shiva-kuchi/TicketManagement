package com.shiva.ITSMIncidentManagementSystem.dto;

import java.sql.Timestamp;

import com.shiva.ITSMIncidentManagementSystem.support.Priority;
import com.shiva.ITSMIncidentManagementSystem.support.Status;

public class IncidentResponse {
	private String title;
	private String description;
	private String priority;
	private Long reportedBy;
	private String referenceNumber;
	private String status;
	private Timestamp slaDeadline;
	private String statusMessge;

	public IncidentResponse() {

	}

	public IncidentResponse(String title, String description, String priority, Long reportedBy,
			String referenceNumber, String status, Timestamp slaDeadline, String statusMessge) {
		super();
		this.title = title;
		this.description = description;
		this.priority = priority;
		this.reportedBy = reportedBy;
		this.referenceNumber = referenceNumber;
		this.status = status;
		this.slaDeadline = slaDeadline;
		this.statusMessge = statusMessge;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Long getReportedBy() {
		return reportedBy;
	}

	public void setReportedBy(Long reportedBy) {
		this.reportedBy = reportedBy;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getSlaDeadline() {
		return slaDeadline;
	}

	public void setSlaDeadline(Timestamp slaDeadline) {
		this.slaDeadline = slaDeadline;
	}

	public String getStatusMessge() {
		return statusMessge;
	}

	public void setStatusMessge(String statusMessge) {
		this.statusMessge = statusMessge;
	}

}
