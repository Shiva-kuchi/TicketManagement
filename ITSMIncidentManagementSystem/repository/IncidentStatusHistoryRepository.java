package com.shiva.ITSMIncidentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiva.ITSMIncidentManagementSystem.entity.IncidentStatusHistory;

import jakarta.persistence.Id;

public interface IncidentStatusHistoryRepository extends JpaRepository<IncidentStatusHistory, Id> {

}
