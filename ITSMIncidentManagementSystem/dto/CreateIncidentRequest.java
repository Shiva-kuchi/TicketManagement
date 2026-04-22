package com.shiva.ITSMIncidentManagementSystem.dto;

public class CreateIncidentRequest {
	private String title;
	private String description;
	private String priority;
	private Long reportedBy;
	private String referenceNumber;

	public CreateIncidentRequest() {

	}

	public CreateIncidentRequest(String title, String description, String priority, Long reportedBy,
			String referenceNumber) {
		super();
		this.title = title;
		this.description = description;
		this.priority = priority;
		this.reportedBy = reportedBy;
		this.referenceNumber = referenceNumber;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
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
}
