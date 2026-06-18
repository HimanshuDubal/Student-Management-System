package com.student.management.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.Dto.FeePaymentRequest;
import com.student.management.models.FeeRecord;
import com.student.management.service.FeeService;

@RequestMapping("/admin/fee")
@RestController
public class FeeController {

	@Autowired
	private FeeService feeService;
	
	@PostMapping("/receive")
	public ResponseEntity<FeeRecord> receiveFee(@RequestBody FeePaymentRequest request){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		FeeRecord feeRecord = feeService.recieveFee(request);
		feeRecord.setTeacherEmail(email);
		
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<FeeRecord>> getAllFeeRecords(){
		  return ResponseEntity.ok(
	                feeService.getAllFeeRecord());
	}
	
	@GetMapping("/history/{enrollmentNumber}")
	public ResponseEntity<List<FeeRecord>> getStudentFeeHistory(@PathVariable String enrollmentNumber){
		 return ResponseEntity.ok(
	                feeService.getStudentFeeHistory(
	                        enrollmentNumber));
	}

}
