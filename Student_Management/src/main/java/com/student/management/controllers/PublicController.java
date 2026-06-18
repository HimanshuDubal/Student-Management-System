package com.student.management.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.Dto.LoginRequest;
import com.student.management.filter.JwtFilter;
import com.student.management.models.Teacher;
import com.student.management.service.StudentService;
import com.student.management.service.TeacherService;
import com.student.management.utils.JwtUtil;

@RestController
@RequestMapping("/public")
public class PublicController {

	@Autowired
	private TeacherService teacherService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/signup")
	public ResponseEntity<?> signup(@RequestBody Teacher teacher){
		try {
			teacherService.saveNewTeacher(teacher);
			return new ResponseEntity<>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request){
		String username = request.getUsername();
		System.out.println("Received username: " + request.getUsername());
		System.out.println("Received password: " + request.getPassword());
		try {
			Authentication auth = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(username, request.getPassword()));
			UserDetails userDetails = (UserDetails) auth.getPrincipal();
			String jwt = jwtUtil.generateToken(userDetails);
			System.out.println(userDetails.getAuthorities());
			return new ResponseEntity<>(jwt,HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>("Incorrct Username or Password",HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping("/create-admin")
	public ResponseEntity<?> createAdmin(@RequestBody Teacher admin){
		try {
			teacherService.saveAdmin(admin);
			return new ResponseEntity<>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
}
