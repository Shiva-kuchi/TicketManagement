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
public class EscalationHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="incident_id")
	private Incident incident;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="escalated_from")
	private User escalatedFrom;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="escalated_to")
	private User escalatedTo;
	private LocalDateTime escalatedAt;
	private String reason;

}
