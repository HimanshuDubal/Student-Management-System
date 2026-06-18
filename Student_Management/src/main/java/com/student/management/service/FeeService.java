package com.student.management.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.management.Dto.FeePaymentRequest;
import com.student.management.models.FeeRecord;
import com.student.management.models.Student;
import com.student.management.models.Teacher;
import com.student.management.repository.FeeRecordRepository;
import com.student.management.repository.StudentRepository;
import com.student.management.repository.TeacherRepository;

@Service
public class FeeService {

	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private FeeRecordRepository feeRecordRepository;
	
	@Autowired
	private  EmailService emailService;
	
	public FeeRecord recieveFee(FeePaymentRequest request) {
		Student student = studentRepository
				.findByEnrollmentNumber(request.getEnrollmentNumber())
				.orElseThrow(() ->
				new RuntimeException("Student Not Found"));
		
		//Validation
		if(request.getPaidAmount() <= 0) {
			throw new RuntimeException("Invalid Amount");
		}
		
		if(request.getPaidAmount() > student.getRemainingFee()) {
			throw new RuntimeException(
					"Paid Amount cannot Exceed Remaining Fee");
		}
		//Create Fee Record
		FeeRecord feeRecord = new FeeRecord();
		
		feeRecord.setStudentName(student.getFirstname()+student.getLastname());
		feeRecord.setEnrollmentNumber(student.getEnrollmentNumber());
		feeRecord.setPaidamount(request.getPaidAmount());
		feeRecord.setMonthpaidFor(request.getMonthPaidFor());
		feeRecord.setPaymentMode(request.getPaymentMode());
		feeRecord.setPaymentDate(LocalDate.now());
		
		student.setRemainingFee(
				student.getRemainingFee()-request.getPaidAmount());
		student.getPaidMonths()
				.add(request.getMonthPaidFor());
		studentRepository.save(student);
		
		
		//Save Fee Record
		FeeRecord savedRecord = feeRecordRepository.save(feeRecord);
		
		sendFeeReceipt(student, feeRecord);
		
		return savedRecord;
	}
	
	private void sendFeeReceipt(
			Student student,
			FeeRecord feeRecord) {
		
		String subject = "Fee Payment Confirmation";
		
		String body =  
				
				"Dear " + student.getFirstname()+" "+student.getLastname() + ",\n\n" +

                "Your fee payment has been received successfully.\n\n" +

                "Enrollment Number : "
                + student.getEnrollmentNumber() + "\n" +

                "Amount Paid : ₹"
                + feeRecord.getPaidamount() + "\n" +

                "Month Paid For : "
                + feeRecord.getMonthpaidFor() + "\n" +

                "Payment Mode : "
                + feeRecord.getPaymentMode() + "\n" +

                "Payment Date : "
                + feeRecord.getPaymentDate() + "\n" +

                "Remaining Fee : ₹"
                + student.getRemainingFee() + "\n\n" +
                
                "Thank You.";	
		
		emailService.sendEmail(student.getEmail(), subject, body);
	}
	
	public List<FeeRecord> getStudentFeeHistory(String enrollmentnumber){
		return feeRecordRepository.findByEnrollmentNumber(enrollmentnumber);
	}
	
	public List<FeeRecord> getAllFeeRecord(){
		return feeRecordRepository.findAll();
	}
	

}
