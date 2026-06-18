package com.student.management.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import com.student.management.models.Teacher;

@EnableMongoRepositories
public interface TeacherRepository extends MongoRepository<Teacher, ObjectId> {

	Teacher findByEmail(String email);
	
	void deleteByEmail(String email);
}
