package com.student.management.Dto;

public class FeePaymentRequest {

	private String enrollmentNumber;
	
	private double paidAmount;
	
	private String monthPaidFor;
	
	private String paymentMode;
	
	private String teacherEmail;

	public String getEnrollmentNumber() {
		return enrollmentNumber;
	}

	public void setEnrollmentNumber(String enrollmentNumber) {
		this.enrollmentNumber = enrollmentNumber;
	}

	public double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getMonthPaidFor() {
		return monthPaidFor;
	}

	public void setMonthPaidFor(String monthPaidFor) {
		this.monthPaidFor = monthPaidFor;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getTeacherEmail() {
		return teacherEmail;
	}

	public void setTeacherEmail(String teacherEmail) {
		this.teacherEmail = teacherEmail;
	}
	

}
