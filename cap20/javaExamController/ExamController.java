package com.example.examapi.controller;

import com.example.examapi.dto.ExamResponse;
import com.example.examapi.service.ExamProcessingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/exams")  // prefijo de todas las rutas
public class ExamController {
	private final ExamProcessingService examProcessingService;
	
	public ExamController(ExamProcessingService examProcessingService) {
		this.examProcessingService = examProcessingService;
	}
	
	@PostMapping(value = "/process", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ExamResponse processExam(
	@RequestPart("file") MultipartFile file,
	@RequestParam("examCode") String examCode) throws Exception {
		
		return examProcessingService.processExam(file, examCode);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)  // código HTTP 400
	public Map<String, Object> rejectExam(IllegalArgumentException e) {
		return Map.of("success", false, "error", e.getMessage());
	}
}
