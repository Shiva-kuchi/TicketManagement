package com.shiva.ITSMIncidentManagementSystem.entity;

import com.shiva.ITSMIncidentManagementSystem.support.Priority;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ServiceLevelAgreement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String priority;
	private int responseTimeMin;
	private int responseTimeMax;
	private boolean isActive;
}
