package com.shiva.ITSMIncidentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiva.ITSMIncidentManagementSystem.entity.Incident;

import jakarta.persistence.Id;

public interface IncidentRepository extends JpaRepository<Incident, Id>{

	Incident findById(Long id);
}	
