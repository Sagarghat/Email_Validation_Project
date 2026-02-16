package com.email.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.email.constants.EmailContants;
import com.email.exception.EmailException;
import com.email.exception.ExtensionNotValidException;
import com.email.model.EmailRequest;
import com.email.service.EmailService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private JavaMailSender javaMailSender;

	@Override
	public void sendEmail(EmailRequest emailRequest, MultipartFile file) {

		MimeMessage mimeMessage = javaMailSender.createMimeMessage();

		try {
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
			mimeMessageHelper.setTo(emailRequest.getTo());
			mimeMessageHelper.setSubject(emailRequest.getSubject());
			mimeMessageHelper.setText(emailRequest.getText() , true);

			if (file.getSize() != 0 || !file.isEmpty()) {
				
				//validateExtension(file);
				mimeMessageHelper.addAttachment(file.getOriginalFilename(), file);
			}
			
			javaMailSender.send(mimeMessage);

		} catch (MessagingException e) {
			throw new EmailException(EmailContants.MESSAGE, HttpStatus.BAD_REQUEST);

		}
	}

	private void validateExtension(MultipartFile file) {
		String fileExtension = file.getOriginalFilename();
		
		//abc.pdf --> ".pdf"
		String extension = fileExtension.substring(fileExtension.lastIndexOf('.'));
		if(!EmailContants.EXTENSION_LIST.contains(extension)) {
			throw new ExtensionNotValidException("Extension not valid",HttpStatus.BAD_REQUEST);
		}
		
	}

}
