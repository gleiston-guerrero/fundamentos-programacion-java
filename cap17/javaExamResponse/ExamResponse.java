package com.example.examapi.dto;

public class ExamResponse {
	private boolean success;
	private StudentData studentData;
	private int correctAnswers;
	private int totalQuestions;
	private double grade;
	private String rawText;
	
	public boolean isSuccess() {
		return success;
	}
	
	public void setSuccess(boolean success) {
		this.success = success;
	}
	
	public StudentData getStudentData() {
		return studentData;
	}
	
	public void setStudentData(StudentData studentData) {
		this.studentData = studentData;
	}
	
	public int getCorrectAnswers() {
		return correctAnswers;
	}
	
	public void setCorrectAnswers(int correctAnswers) {
		this.correctAnswers = correctAnswers;
	}
	
	public int getTotalQuestions() {
		return totalQuestions;
	}
	
	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}
	
	public double getGrade() {
		return grade;
	}
	
	public void setGrade(double grade) {
		this.grade = grade;
	}
	
	public String getRawText() {
		return rawText;
	}
	
	public void setRawText(String rawText) {
		this.rawText = rawText;
	}
}
