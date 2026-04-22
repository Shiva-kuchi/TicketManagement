package com.shiva.ITSMIncidentManagementSystem.support;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Map;

import com.shiva.ITSMIncidentManagementSystem.exception.PriorityNotFoundException;

public final class SlaPolicyResolver {

	private static final Map<String, Integer> SLA_HOURS_BY_PRIORITY = Map.of("CRITICAL", 1, "HIGH", 2, "MEDIUM", 24,
			"LOW", 48);

	private SlaPolicyResolver() {
	}

	public static Timestamp resolveDeadline(String priority) {
		Integer hours = SLA_HOURS_BY_PRIORITY.get(priority.toUpperCase());
		if (hours == null) {
			throw new PriorityNotFoundException("No SLA defined for priority: " + priority);
		}
		return Timestamp.valueOf(LocalDateTime.now().plusHours(hours));

	}
}
