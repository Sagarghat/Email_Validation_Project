package com.email.model;

import java.io.Serializable;
import java.util.Arrays;

import com.email.annotation.EmailAnnotation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmailRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@EmailAnnotation
	private String[] to;

	private String subject;

	@NotNull(message = "text field should not be null")
	@NotBlank(message = "text field should not be blank")
	private String text;

	public EmailRequest(String[] to, String subject, String text) {
		super();
		this.to = to;
		this.subject = subject;
		this.text = text;
	}

	public EmailRequest() {
		super();
	}

	public String[] getTo() {
		return to;
	}

	public void setTo(String[] to) {
		this.to = to;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	@Override
	public String toString() {
		return "EmailRequest [to=" + Arrays.toString(to) + ", subject=" + subject + ", text=" + text + "]";
	}

}
