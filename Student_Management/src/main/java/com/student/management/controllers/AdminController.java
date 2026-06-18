package com.student.management.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.service.StudentService;
import com.student.management.service.TeacherService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private TeacherService teacherService;
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/Find-All-Teacher")
	public ResponseEntity<?> getAllTeacher(){
		List<Teacher> teachers = teacherService.findAllTeacher();
		if(teachers != null && !teachers.isEmpty()) {
			return new ResponseEntity<>(teachers,HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/Find-All-Students")
	public ResponseEntity<?> getAllStudents(){
		List<Student> students = studentService.getAllStudent(); 
		if(students != null && !students.isEmpty()) {
			return new ResponseEntity<>(students,HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/Find-By-Course")
	public ResponseEntity<?> getStudentByCourse(@RequestParam(required = false) String course){
		List<Student> students;
		
		if(course == null || course.isEmpty()) {
			students = studentService.getAllStudent();
			return new ResponseEntity<>(students,HttpStatus.OK);
		}else {
			students = studentService.getAllStudentByCourse(course);
			return new ResponseEntity<>(students,HttpStatus.OK);
		}
		
		}
	
	@GetMapping("/searchStudent")
	public ResponseEntity<?> getStudentByEnrollment(@RequestParam String enrollment){
		Optional<Student> student = Optional.of(studentService.getStudentByEnroll(enrollment).orElseThrow(
				() -> new RuntimeException("Student Not Found with This Enrollment Number")));
		return new ResponseEntity<>(student,HttpStatus.OK);
	}
	
	@DeleteMapping("/DeleteTeacher")
	public ResponseEntity<?> deleteTeacher(@PathVariable String email){
		try {
			teacherService.deleteTeacherByEmail(email);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	

}
