package com.student.management.service;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.repository.StudentRepository;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class StudentService {
	
	@Autowired
	private StudentRepository student_repo;
	
	@Autowired
	private TeacherService teacherService;
	
	@Autowired
	private PasswordGeneratorService passwordGeneratorService;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private SequenceGeneratorService sequenceGeneratorService;
	
	private static final PasswordEncoder passwordEncoder = new BcryptPassword4jPasswordEncoder();
	
	public void saveStudent(Student student) {
		student_repo.save(student);
	}
	
	public List<Student> getAllStudent(){
		return student_repo.findAll();
	}
	
	public Optional<Student> findById(ObjectId id) {
		return student_repo.findById(id);
	}
	
	public void deleteStudent(ObjectId id) {
		student_repo.deleteById(id);
	}

	public void saveUpdatedStudent(String email,String enrollment,Student updatedStudent) {
		 Teacher teacher = teacherService.findByEmail(email);
		 List<Student> collcet = teacher.getStudents().stream().filter(student -> student.getEnrollmentNumber().equals(enrollment)).collect(Collectors.toList());
		 if(!collcet.isEmpty()) {
			 Optional<Student> studentinDB = student_repo.findByEnrollmentNumber(enrollment);
			 if(studentinDB.isPresent()) {
					Student old = studentinDB.get();
					old.setFirstname(updatedStudent.getFirstname());
					old.setLastname(updatedStudent.getLastname());
					old.setAge(updatedStudent.getAge());
					old.setCourse(updatedStudent.getCourse());
					old.setEmail(updatedStudent.getEmail());
					old.setSubject(updatedStudent.getSubject());
					student_repo.save(old);
				}
				
		 }
		
	}
	
	public void saveStudent(Student student,String email) {
		try {
		
		// creating Enrollment number for Student	
			
		Teacher teacher = teacherService.findByEmail(email);
		teacher.setCreatedAt(LocalDateTime.now());
		String subjectCode = getSubjectCode(student.getSubject());
		String year = String.valueOf(Year.now().getValue());
		String key = subjectCode + 	"-" + year;
		long sequence = sequenceGeneratorService.generateSequence(key);
		String formattedSequence = String.format("%04d", sequence);
		String enrollmentNo = subjectCode + "-" + year + "-" + formattedSequence;
		student.setEnrollmentNumber(enrollmentNo);
		
		// creating password for student
		
		String rawPassword = PasswordGeneratorService.generatePassword(8);
		student.setPassword(passwordEncoder.encode(rawPassword));
		student.setRole("STUDENT");
		Student saved = student_repo.save(student);
		teacher.getStudents().add(saved);
		teacherService.saveTeacher(teacher);
		
		// sending password to the Student on it's Email
		String emailBody = 
		        "Student Management System\n\n" +

		        "Student Account Created Successfully\n\n" +

		        "Dear " + saved.getFirstname() + " " + saved.getLastname() + ",\n\n" +

		        "Welcome to the Student Management System.\n" +
		        "Your student account has been created successfully.\n\n" +

		        "Please use the following credentials to access your profile.\n\n" +

		        "Enrollment Number : " + saved.getEnrollmentNumber() + "\n" +
		        "Temporary Password : " + rawPassword + "\n\n" +

		        "Security Notice:\n" +
		        "Please change your password immediately after your first login.\n" +
		        "Do not share your credentials with anyone.\n\n" +

		        "Login Steps:\n" +
		        "1. Open Student Portal\n" +
		        "2. Enter your Enrollment Number\n" +
		        "3. Enter the Temporary Password\n" +
		        "4. Login Successfully\n" +
		        "5. Change Your Password\n\n" +

		        "If you experience any login issues, please contact your institute administrator.\n\n" +

		        "Regards,\n" +
		        "Student Management Team\n\n" +

		        "This is an automated email. Please do not reply.";
		emailService.sendEmail( 
		        saved.getEmail(),
		        "Welcome to Student Management System",
		        emailBody);
		}catch(Exception e) {
			System.out.println(e);
			throw new RuntimeException("An Error Occured while saving the Entry",e);
		}
	}
	
	public boolean deleteStudent(ObjectId id,String email) {
		boolean removed = false;
		try {
			Teacher teacher = teacherService.findByEmail(email);
			removed = teacher.getStudents().removeIf(x -> x.getId().equals(id));
			if(removed) {
				teacherService.saveTeacher(teacher);
				student_repo.deleteById(id);
			}
		}catch(Exception e) {
			System.out.println(e);
			throw new RuntimeException("An Error Occured while Deleting the Entry",e);
		}
		return removed;
	}
	
	public List<Student> getAllStudentByCourse(String course){
		return student_repo.findByCourse(course);
	}
	
	private String getSubjectCode(String subject) {
		return subject.toUpperCase().substring(0,4);
	}
	
	public Optional<Student> getStudentByEnroll(String enrollment){
		return student_repo.findByEnrollmentNumber(enrollment);
	}
	
	public void deleteStudentByEnrollmentNumber(String enrollmentno,String email) {
		Teacher teacher = teacherService.findByEmail(email);
		if(teacher == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Teahcer not Found");
		}
		
		boolean removed = teacher.getStudents().removeIf(student -> student.getEnrollmentNumber().equals(enrollmentno));
		if(!removed) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not Found");
		}
		teacherService.saveTeacher(teacher);
		student_repo.deleteByEnrollmentNumber(enrollmentno);
	}
}
