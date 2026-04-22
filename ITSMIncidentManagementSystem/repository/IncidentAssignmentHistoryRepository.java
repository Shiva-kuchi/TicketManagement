package com.shiva.ITSMIncidentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiva.ITSMIncidentManagementSystem.entity.IncidentAssignmentHistory;

import jakarta.persistence.Id;

public interface IncidentAssignmentHistoryRepository extends JpaRepository<IncidentAssignmentHistory, Id>{

}
