package com.shiva.ITSMIncidentManagementSystem.support;

import java.util.Collections;
import java.util.Set;

public class Role {

	private static final Set<String> ALLOWED_ROLES = Set.of("MANAGER", "TECH LEAD", "TEAM LEAD", "SENIOR DEVELOPER",
			"JUNIOR DEVELOPER", "FRESHER", "REPORTER");

	private static final Set<String> ASSIGNMENT_ELIGIBLE_ROLES = Set.of("MANAGER", "TEAM LEAD", "TECH LEAD");

	private static final Set<String> ELIGIBLE_ASSIGNEES = Set.of("SENIOR DEVELOPER", "JUNIOR DEVELOPER", "FRESHER");

	public String role;

	public Role() {

	}

	public Role(String role) {
		this.role = role;
	}

	public static boolean validateRole(String role) {
		return role != null && ALLOWED_ROLES.contains(role.toUpperCase());
	}

	public Set<String> getAllRoleList() {
		return Collections.unmodifiableSet(ALLOWED_ROLES);
	}

	public static Set<String> getAssignmentEligibleRoles() {
		return ASSIGNMENT_ELIGIBLE_ROLES;
	}

	public static Set<String> getEligibleAssignees() {
		return ELIGIBLE_ASSIGNEES;
	}

	public static boolean canAssignTicket(String role) {
		return role != null && ASSIGNMENT_ELIGIBLE_ROLES.contains(role);
	}
}
