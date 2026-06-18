package com.student.management.repository;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.stereotype.Repository;


import com.student.management.models.Student;

@EnableMongoRepositories
public interface StudentRepository extends MongoRepository<Student,ObjectId>{
	
	List<Student> findByCourse(String course);
	
	Optional<Student> findByEnrollmentNumber(String enrollmentNumber);
	
	void deleteByEnrollmentNumber(String enrollment);
}
