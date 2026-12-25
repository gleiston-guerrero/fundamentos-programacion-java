package com.example.examapi.service;
import com.example.examapi.dto.ExamResponse;
import com.example.examapi.dto.StudentData;
import com.example.examapi.util.TextParsingUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
@Service
public class ExamProcessingService {
	
	private final OcrService ocrService;
	private final AnswerKeyService answerKeyService;
	public ExamProcessingService(OcrService ocrService, AnswerKeyService answerKeyService) {
		this.ocrService = ocrService;
		this.answerKeyService = answerKeyService;
	}
	
	public ExamResponse processExam(MultipartFile multipartFile, String examCode) throws Exception {
		File tempFile = Files.createTempFile("exam_", ".jpg").toFile();
		multipartFile.transferTo(tempFile);
		String rawText = ocrService.readText(tempFile);
		StudentData data = TextParsingUtil.extractFields(rawText, examCode);
		
		if (data.getSubject() == null || data.getSubject().isBlank()) {
			data.setSubject(answerKeyService.getSubject(data.getExamCode()));
		}
		String answerKey = answerKeyService.getAnswerKey(data.getExamCode());
		
		int correct = calculateCorrectAnswers(
		normalizeAnswers(data.getRecognizedAnswers()),
		normalizeAnswers(answerKey)
		);
		int total = countAnswers(normalizeAnswers(answerKey));
		double grade = total == 0 ? 0.0 : Math.round((correct * 10.0 / total) * 100.0) / 100.0;
		
		ExamResponse response = new ExamResponse();
		response.setSuccess(true);
		response.setStudentData(data);
		response.setCorrectAnswers(correct);
		response.setTotalQuestions(total);
		response.setGrade(grade);
		response.setRawText(rawText);
		tempFile.delete();  // no se ejecuta si antes hubo una excepción
		
		return response;
	}
	private String[] normalizeAnswers(String answers) {
		if (answers == null || answers.isBlank()) {
			return new String[0];  // arreglo vacío en lugar de null
		}
		return answers.replace(" ", "").split(",");  // una por posición
	}
	
	private int countAnswers(String[] answers) {
		return answers.length;
	}
	private int calculateCorrectAnswers(String[] recognized, String[] key) {
		int limit = Math.min(recognized.length, key.length);
		int correct = 0;
		for (int i = 0; i < limit; i++) {
			if (recognized[i].equalsIgnoreCase(key[i])) {
				correct++;
			}
		}
		return correct;
	}
}
