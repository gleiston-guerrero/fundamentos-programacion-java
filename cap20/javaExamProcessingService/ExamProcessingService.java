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
		String rawText = readImage(multipartFile);
		StudentData data = TextParsingUtil.extractFields(rawText, examCode);
		requireField("ESTUDIANTE", data.getStudentName());
		requireField("MATRICULA", data.getStudentId());
		requireField("RESPUESTAS", data.getRecognizedAnswers());
		
		String answerKey = answerKeyService.getAnswerKey(data.getExamCode());
		if (answerKey.isBlank()) {  // sin clave no hay nota posible
			throw new IllegalArgumentException("Examen desconocido: " + data.getExamCode());
		}
		if (data.getSubject() == null || data.getSubject().isBlank()) {
			data.setSubject(answerKeyService.getSubject(data.getExamCode()));
		}
		
		int correct = calculateCorrectAnswers(
		normalizeAnswers(data.getRecognizedAnswers()),
		normalizeAnswers(answerKey)
		);
		int total = countAnswers(normalizeAnswers(answerKey));
		double grade = Math.round((correct * 10.0 / total) * 100.0) / 100.0;
		
		ExamResponse response = new ExamResponse();
		response.setSuccess(true);
		response.setStudentData(data);
		response.setCorrectAnswers(correct);
		response.setTotalQuestions(total);
		response.setGrade(grade);
		response.setRawText(rawText);
		return response;
	}
	
	private String readImage(MultipartFile multipartFile) throws Exception {
		File tempFile = Files.createTempFile("exam_", ".jpg").toFile();
		try {
			multipartFile.transferTo(tempFile);
			return ocrService.readText(tempFile);
		} finally {
			tempFile.delete();  // se borra aunque el OCR falle
		}
	}
	
	private void requireField(String field, String value) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException("Campo no encontrado: " + field);
		}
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
