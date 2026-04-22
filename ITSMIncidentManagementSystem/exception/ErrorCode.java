package com.shiva.ITSMIncidentManagementSystem.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    USER_NOT_FOUND("EV5645", "error.user.notfound", HttpStatus.NOT_FOUND),
    INVALID_REQUEST("EV1238", "error.invalid.request", HttpStatus.BAD_REQUEST),
    INTERNAL_ERROR("EV0001", "error.generic", HttpStatus.INTERNAL_SERVER_ERROR),
	INCIDENT_NOT_FOUND("EV5646", "error.incident.notfound", HttpStatus.NOT_FOUND);

    private final String code;
    private final String messageKey;
    private final HttpStatus status;

    ErrorCode(String code, String messageKey, HttpStatus status) {
        this.code = code;
        this.messageKey = messageKey;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getMessageKey() {
        return messageKey;
    }

    public HttpStatus getStatus() {
        return status;
    }
}