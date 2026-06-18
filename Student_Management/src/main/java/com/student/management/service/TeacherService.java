package com.student.management.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

import com.student.management.models.Teacher;
import com.student.management.repository.TeacherRepository;

@Service
public class TeacherService {

	@Autowired
	private TeacherRepository teacherRepository;
	
	private static final PasswordEncoder passwordEncoder = new BcryptPassword4jPasswordEncoder();
	
	public void saveNewTeacher(Teacher entity) {
		entity.setPassword(passwordEncoder.encode(entity.getPassword()));
		entity.setRole(Arrays.asList("Teacher"));
		teacherRepository.save(entity);
	}
	
	public void saveTeacher(Teacher teacher) {
		teacherRepository.save(teacher);
	}
	
	public List<Teacher> findAllTeacher(){
		return teacherRepository.findAll();
	}
	
	public Optional<Teacher> saveUpdatedTeacher(ObjectId id,Teacher updatedteacher) {
		Optional<Teacher> existingTeacher = teacherRepository.findById(id);
		
		if(existingTeacher.isPresent()) {
			Teacher t1 = existingTeacher.get();
			
			t1.setUsername(updatedteacher.getUsername());
			t1.setPassword(passwordEncoder.encode(updatedteacher.getPassword()));
			t1.setSubject(updatedteacher.getSubject());
			
			return Optional.of(teacherRepository.save(t1));
		}
		return Optional.empty();
	}
	
	public Optional<Teacher> findById(ObjectId id){
		return teacherRepository.findById(id);
	}
	
	public void deleteTeacher(ObjectId id) {
		teacherRepository.deleteById(id);
	}
	
	public Teacher findByEmail(String email) {
		return teacherRepository.findByEmail(email);
	}
	
	public void saveAdmin(Teacher admin) {
		admin.setPassword(passwordEncoder.encode(admin.getPassword()));
		admin.setRole(Arrays.asList("ADMIN","Teacher"));
		teacherRepository.save(admin);
	}
	
	public void deleteTeacherByEmail(String email) {
		teacherRepository.deleteByEmail(email);
	}

}
