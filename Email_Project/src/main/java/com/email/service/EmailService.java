package com.email.service;

import org.springframework.web.multipart.MultipartFile;

import com.email.model.EmailRequest;

public interface EmailService {
	
	void sendEmail(EmailRequest emailRequest, MultipartFile file);

}
