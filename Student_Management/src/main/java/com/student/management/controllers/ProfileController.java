package com.student.management.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.models.Student;
import com.student.management.service.StudentService;


@RequestMapping("/Student_Profile")
@RestController()
public class ProfileController {

	@Autowired
	private StudentService studentService;
	
	@GetMapping()
	public ResponseEntity<?> getStudentProfile(Authentication auth){
		String enroll = auth.getName();
		
		Optional<Student> student = Optional.of(studentService.getStudentByEnroll(enroll)
				.orElseThrow(() -> new RuntimeException("Student Not Found")));
		return new ResponseEntity<>(student,HttpStatus.OK);
	}

}
