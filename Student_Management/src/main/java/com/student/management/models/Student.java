package com.student.management.models;

import java.util.ArrayList;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
public class Student {
	
	@Id
	private ObjectId id;
	
	private String firstname;
	private String lastname;
	private String email;
	private String enrollmentNumber;
	private String subject;
	private String course;
	private int age;
	private String role;
	private String password;
	
	private double totalCourseFee;;
	private double remainingFee;
	
	private String mobileNo;
	private List<String> paidMonths = new ArrayList<>();
	
	
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public ObjectId getId() {
		return id;
	}
	public void setId(ObjectId id) {
		this.id = id;
	}
	public String getEnrollmentNumber() {
		return enrollmentNumber;
	}
	public void setEnrollmentNumber(String enrollmentNumber) {
		this.enrollmentNumber = enrollmentNumber;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public double getTotalCourseFee() {
		return totalCourseFee;
	}
	public void setTotalCourseFee(double totalCourseFee) {
		this.totalCourseFee = totalCourseFee;
	}
	public double getRemainingFee() {
		return remainingFee;
	}
	public void setRemainingFee(double remainingFee) {
		this.remainingFee = remainingFee;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public List<String> getPaidMonths() {
		return paidMonths;
	}
	public void setPaidMonths(List<String> paidMonths) {
		this.paidMonths = paidMonths;
	}
	

}
