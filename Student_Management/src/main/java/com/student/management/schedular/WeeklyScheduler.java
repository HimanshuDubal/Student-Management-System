package com.student.management.schedular;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.student.management.models.Student;
import com.student.management.repository.StudentRepository;
import com.student.management.service.EmailService;
import com.student.management.service.StudentService;
import java.util.List;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WeeklyScheduler {

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private StudentService studentService;
	
	@Scheduled(cron = "0 0 10 L * ?")
	public void sendWeeklyEmailtoStudents() {
		 List<Student> students = studentService.getAllStudent();
		 if(!students.isEmpty()) {
			 for(Student student : students) {
				 emailService.sendEmail(student.getEmail(),"Weekly Update 📚","Hello "+student.getFirstname()+student.getLastname()+",\nThis is your weekly academic update.");
			 }
		 }
		 System.out.println("Weekly Email Sent Seccussfully");
	}

}
