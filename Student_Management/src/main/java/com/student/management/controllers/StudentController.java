package com.student.management.controllers;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;

import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.service.StudentService;
import com.student.management.service.TeacherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/Student")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@Autowired
	private TeacherService teacherService;
	
	@PostMapping("/addStudent")
	public ResponseEntity<Student> createStudent(@RequestBody Student student){
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			String email = auth.getName();
			
			studentService.saveStudent(student,email);
			return new ResponseEntity<>(HttpStatus.CREATED);
		}catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/FindAllStudent")
	public ResponseEntity<List<Student>> getAllstudent(){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		
		Teacher teacher = teacherService.findByEmail(email);
		List<Student> list = teacher.getStudents();
		
		if(list.size() <= 0) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(list);
	}
	
	@GetMapping("id/{id}")
	public ResponseEntity<Optional<Student>> getStudent(@PathVariable ObjectId id){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		Teacher teacher = teacherService.findByEmail(email);
		List<Student> collect = teacher.getStudents().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());
		if(!collect.isEmpty()) {
			Optional<Student> student = studentService.findById(id);
			if(student.isPresent()) {
				return ResponseEntity.status(HttpStatus.OK).body(student);
			}
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("id/{id}")
	public ResponseEntity<Student> deleteStudent(@PathVariable ObjectId id){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
//		ObjectId id = student.getId();
		boolean removed = studentService.deleteStudent(id, email);
		if(removed) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
	}
	
	@DeleteMapping("/Delete-By-Enrollment")
	public ResponseEntity<?> deleteStudentByEnrollmentNo(@RequestParam String enrollment){
		Authentication auth =  SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		studentService.deleteStudentByEnrollmentNumber(enrollment, email);
		return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/Enrollment/{enrollment}")
	public ResponseEntity<Student> updateStudent(
	        @PathVariable String enrollment,
	        @RequestBody Student updatedStudent) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		Teacher teacher = teacherService.findByEmail(email);
		try {
			studentService.saveUpdatedStudent(email, enrollment, updatedStudent);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}


}
