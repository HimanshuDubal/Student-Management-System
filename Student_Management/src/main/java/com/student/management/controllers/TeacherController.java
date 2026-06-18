package com.student.management.controllers;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.Dto.EmailRequest;
import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.repository.TeacherRepository;
import com.student.management.service.EmailService;
import com.student.management.service.EmailServiceImpl;
import com.student.management.service.TeacherService;

@RequestMapping("/Teacher")
@RestController
public class TeacherController {

	@Autowired
	private TeacherService teacherService;
	
	@Autowired
	private TeacherRepository teacherRepository;
	
	@Autowired
	private EmailService emailService;
	
	/*@PostMapping("/AddTeacher")
	public ResponseEntity<Teacher> createTeacher(@RequestBody Teacher teacher){
		try {
			teacherService.saveTeacher(teacher);
			return new ResponseEntity<>(HttpStatus.CREATED);
			
		}catch(Exception e) {
			return new  ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}*/
	
	/*@GetMapping("/FindAllTeacher")
	public ResponseEntity<List<Teacher>> findAllTeacher(){
		List<Teacher> list = teacherService.findAllTeacher();
		if(list.size() <= 0) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(list);
	}*/
	
	/*@GetMapping("id/{id}")
	public ResponseEntity<Optional<Teacher>> getTeacherByid(@PathVariable ObjectId id){
		Optional<Teacher> t1 = teacherService.findById(id);
		if(t1.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(t1);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}*/
	
	@PostMapping("/send-email")
	public ResponseEntity<?> sendEmailToStudents(@RequestBody EmailRequest request){
		try {
		emailService.sendBulkEmail(
				request.getStudentEmails(),
				request.getSubject(),
				request.getMessage()
				);
		return new ResponseEntity<>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
/*	@GetMapping("/FindAllStudent")
	public ResponseEntity<List<Student>> getAllStudent(){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		
		Teacher teacher = teacherService.findByEmail(email);
		List<Student> all = teacher.getStudents();
		if(all.size() <= 0) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(all);
	}
/*	
	/*@DeleteMapping()
	public ResponseEntity<?> deleteTeacher(@RequestBody Teacher teaher){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		try {
			teacherRepository.deleteByEmail(auth.getName());
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}*/
	
	@PutMapping()
	public ResponseEntity<?> updateTeacher(@RequestBody Teacher teacher){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		Teacher teacherInDB = teacherService.findByEmail(email);
		if(teacherInDB != null) {
			teacherInDB.setUsername(teacher.getUsername());
			teacherInDB.setPassword(teacher.getPassword());
			teacherInDB.setSubject(teacher.getSubject());
			teacherService.saveNewTeacher(teacherInDB);
		}
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	

}
