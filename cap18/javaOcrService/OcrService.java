package com.example.examapi.service;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class OcrService {
	
	@Value("${ocr.tessdata.path}")
	private String tessdataPath;
	
	@Value("${ocr.language}")
	private String language;
	
	public String readText(File imageFile) throws TesseractException {
		ITesseract tesseract = new Tesseract();
		tesseract.setDatapath(tessdataPath);
		tesseract.setLanguage(language);
		return tesseract.doOCR(imageFile);
	}
}
