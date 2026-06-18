package com.student.management.Dto;

import java.util.List;

import lombok.Data;

@Data
public class EmailRequest {

	private List<String> studentEmails;
	private String subject;
	private String message;
	
	public List<String> getStudentEmails() {
		return studentEmails;
	}
	public void setStudentEmails(List<String> studentEmails) {
		this.studentEmails = studentEmails;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
