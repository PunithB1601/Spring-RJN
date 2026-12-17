package com.dcl.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.dcl.entity.Employee;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender jms;
	
	public void createAccountMail(Employee e) {
		SimpleMailMessage message=new SimpleMailMessage();
		message.setTo(e.getEmpMailId());
		message.setSubject("DCL Account Created!");
		
		message.setText("Dear "+e.getEmpName()+", "
				+ "Your account has been Created. Your Account Id is EMP0"+e.getEmpId());
		jms.send(message);
	}
}
