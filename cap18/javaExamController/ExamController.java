package com.example.examapi.controller;

import com.example.examapi.dto.ExamResponse;
import com.example.examapi.service.ExamProcessingService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
}
