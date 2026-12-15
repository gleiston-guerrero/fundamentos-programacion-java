package com.example.examapi.dto;

public class StudentData {
	private String studentName;
	private String studentId;
	private String subject;
	private String examCode;
	private String recognizedAnswers;
	
	public String getStudentName() {
		return studentName;
	}
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public String getStudentId() {
		return studentId;
	}
	
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	
	public String getSubject() {
		return subject;
	}
	
	public void setSubject(String subject) {
		this.subject = subject;
	}
	
	public String getExamCode() {
		return examCode;
	}
	
	public void setExamCode(String examCode) {
		this.examCode = examCode;
	}
	
	public String getRecognizedAnswers() {
		return recognizedAnswers;
	}
	
	public void setRecognizedAnswers(String recognizedAnswers) {
		this.recognizedAnswers = recognizedAnswers;
	}
}
