package com.student.management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import com.student.management.models.Counter;

@EnableMongoRepositories
public interface CounterRepository extends MongoRepository<Counter,String>{

}
