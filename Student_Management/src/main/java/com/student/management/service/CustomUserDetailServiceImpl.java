package com.student.management.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.repository.StudentRepository;
import com.student.management.repository.TeacherRepository;

@Service
public class CustomUserDetailServiceImpl implements UserDetailsService{

//	@Autowired
//	private StudentService studentService;
	
//	@Autowired
//	private TeacherService teacherService;
	
	private final TeacherRepository teacherRepository;
	private final StudentRepository studentRepository;
	
	public CustomUserDetailServiceImpl(TeacherRepository teacherRepository,StudentRepository studentRepository) {
		this.teacherRepository = teacherRepository;
		this.studentRepository = studentRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Teacher teacher = teacherRepository.findByEmail(username);
		// check if the username and password for teacher
		if(teacher != null) {
			// System.out.println("=== TEACHER FOUND ===");
		    //  System.out.println("Email: " + teacher.getEmail());
		    //    System.out.println("Password from DB: " + teacher.getPassword());
			return User.builder()
					.username(teacher.getEmail())
					.password(teacher.getPassword())
					.roles(teacher.getRole().toArray(new String[0]))
					.build();
					
		}
		//check if the username and password for student
		Optional<Student> student = studentRepository.findByEnrollmentNumber(username);
		
		if(student.isPresent()) {
			return User.builder()
					.username(student.get().getEnrollmentNumber())
					.password(student.get().getPassword())
					.roles("STUDENT")
					.build();
		}
		System.out.println("=== USER NOT FOUND: " + username + " ===");
		throw new UsernameNotFoundException("User not found");
	}

}
