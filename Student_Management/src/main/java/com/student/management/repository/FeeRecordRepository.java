package com.student.management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.student.management.models.FeeRecord;
import java.util.List;


public interface FeeRecordRepository extends MongoRepository<FeeRecord, String>{

	List<FeeRecord> findByEnrollmentNumber(String enrollmentNumber);
	
	List<FeeRecord> findByTeacherEmail(String teacherEmail);
	
	List<FeeRecord> findByMonthpaidFor(String monthpaidFor);
}
