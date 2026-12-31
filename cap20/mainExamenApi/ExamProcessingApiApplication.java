package com.example.examapi;  // coincide con la ruta de carpetas

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// En el paquete raíz: Spring detecta las clases de sus subpaquetes
@SpringBootApplication
public class ExamProcessingApiApplication {
	// Punto de entrada, como en cualquier programa Java
	public static void main(String[] args) {
		SpringApplication.run(ExamProcessingApiApplication.class, args);
	}
}
