package com.example.examapi.util;

import com.example.examapi.dto.StudentData;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextParsingUtil {
	public static StudentData extractFields(String text, String examCodeFromRequest) {
		StudentData data = new StudentData();
		// \\ en el texto Java equivale a una \ en el patrón
		data.setStudentName(extract(text, "ESTUDIANTE\\s*:\\s*(.+)"));
		data.setStudentId(extract(text, "MATRICULA\\s*:\\s*(.+)"));
		data.setSubject(extract(text, "ASIGNATURA\\s*:\\s*(.+)"));
		
		String examCodeInText = extract(text, "CODIGO_EXAMEN\\s*:\\s*(.+)");
		if (examCodeInText == null || examCodeInText.isBlank()) {
			data.setExamCode(examCodeFromRequest);
		} else {
			data.setExamCode(examCodeInText);
		}
		
		String answers = extract(text, "RESPUESTAS\\s*:\\s*([A-Z, ]+)");
		data.setRecognizedAnswers(answers == null ? "" : answers.replace(" ", ""));
		
		return data;
	}
	
	private static String extract(String text, String regex) {
		Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(text);
		if (matcher.find()) {  // busca la primera coincidencia
			return matcher.group(1).trim();  // sin espacios extremos
		}
		return "";
	}
}
