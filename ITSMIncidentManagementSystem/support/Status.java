package com.shiva.ITSMIncidentManagementSystem.support;

import java.util.Collections;
import java.util.Set;

public class Status {

	private final static Set<String> ALLOWED_STATUS = Set.of("CREATED", "OPEN", "INPROGRESS", "QA", "ASSIGNED");

	public static boolean validateStatus(String status) {
		return status != null && ALLOWED_STATUS.contains(status);
	}

	public static Set<String> getAllStatusList() {
		return Collections.unmodifiableSet(ALLOWED_STATUS);
	}
}
