package com.shiva.ITSMIncidentManagementSystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class RootCauseAnalysis {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "incident_id", nullable = false)
	private Incident incident;
	private String rootCause;
	private String resolution;
	private String preventiveAction;
	
	@ManyToOne
	@JoinColumn(name="user_id", nullable=false)
	private User createdBy;	
	private LocalDateTime createdAt;

}
