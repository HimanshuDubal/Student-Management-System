package com.student.management.service;

import java.security.SecureRandom;

import org.springframework.stereotype.Service;

@Service
public class PasswordGeneratorService {

	private static final String CHARACTERS = "0123456789";
	
	private static final SecureRandom random = new SecureRandom();
	
	public static String generatePassword(int length) {
		StringBuilder password = new StringBuilder();
		
		for(int i=0;i<length;i++) {
			password.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
		}
		return password.toString();
	}

}
