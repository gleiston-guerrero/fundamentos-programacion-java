package com.example.examapi.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AnswerKeyService {
	
	private final Map<String, String> answerKeys = new HashMap<>();
	private final Map<String, String> subjects = new HashMap<>();
	
	public AnswerKeyService() {
		answerKeys.put("MAT-001", "A,C,B,D,A");
		subjects.put("MAT-001", "Programacion Basica");
	}
	
	public String getAnswerKey(String examCode) {
		return answerKeys.getOrDefault(examCode, "");  // "" si no existe
	}
	
	public String getSubject(String examCode) {
		return subjects.getOrDefault(examCode, "Asignatura no identificada");
	}
}
