package com.shiva.ITSMIncidentManagementSystem.util;

public class ValidationUtils {

	public static boolean isEmptyString(String str) {
		return str == null || "".equalsIgnoreCase(str.trim());
	}
}
