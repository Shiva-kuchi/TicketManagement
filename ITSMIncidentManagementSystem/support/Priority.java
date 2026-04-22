package com.shiva.ITSMIncidentManagementSystem.support;

import java.util.Collections;
import java.util.Set;

public class Priority {

	private static final Set<String> ALLOWED_PRIORITIES = Set.of("CRITICAL", "HIGH", "MEDIUM", "LOW");

	private String priority;

	public Priority() {
	}

	public Priority(String priority) {
		this.priority = priority;
	}

	public static boolean isValid(String priority) {
		return priority != null && ALLOWED_PRIORITIES.contains(priority.toUpperCase());
	}

	public static Set<String> getAllowedPriorities() {
		return Collections.unmodifiableSet(ALLOWED_PRIORITIES);
	}
}
