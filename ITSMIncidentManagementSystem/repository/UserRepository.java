package com.shiva.ITSMIncidentManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shiva.ITSMIncidentManagementSystem.entity.User;

import jakarta.persistence.Id;

@Repository
public interface UserRepository extends JpaRepository<User,Id>{

	User findById(Long id);

}
