package com.wip.employeemanagementapi.exception;

import java.time.LocalDateTime;

public class APIResponse {

	private LocalDateTime timestamp;

	private Integer status;

	private Object message;

	public APIResponse() {
		super();
	}

	public APIResponse(
			LocalDateTime timestamp,
			Integer status,
			Object message) {

		super();

		this.timestamp = timestamp;
		this.status = status;
		this.message = message;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(
			LocalDateTime timestamp) {

		this.timestamp = timestamp;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Object getMessage() {
		return message;
	}

	public void setMessage(Object message) {
		this.message = message;
	}
}