import java.util.Scanner;

public class ControlCalificacionesIntegrado {
	public static void main(String[] args) {
		// =========================================================
		// EJERCICIO INTEGRADOR DE ESTRUCTURAS DE CONTROL
		// ---------------------------------------------------------
		// Este programa integra:
		// 1. Selección simple
		// 2. Selección doble
		// 3. Condiciones simples y compuestas
		// 4. Evaluación directa de variables booleanas
		// 5. Anidamiento de decisiones
		// 6. Selección múltiple con switch
		// 7. Repetición condicional con while
		// 8. Repetición con postcondición mediante do-while
		// 9. Repetición por contador con for
		// 10. Contadores y acumuladores
		// 11. Menú de opciones en una aplicación de SI
		// =========================================================
		
		Scanner entrada = new Scanner(System.in);
		
		// ---------------------------------------------------------
		// DECLARACIÓN DE VARIABLES GENERALES DEL PROGRAMA
		// ---------------------------------------------------------
		int cantidadEstudiantes;   // Cantidad total de estudiantes a procesar
		int contador = 0;          // Contador principal del ciclo while
		int aprobados = 0;         // Contador de estudiantes aprobados
		int reprobados = 0;        // Contador de estudiantes reprobados
		int excelentes = 0;        // Contador de estudiantes con nota excelente
		int notasAltas = 0;        // Contador de notas altas (85 o más)
		double sumaNotas = 0;      // Acumulador para sumar todas las notas
		double promedio = 0;       // Promedio general del grupo
		double nota;               // Nota individual ingresada
		boolean datosProcesados = false; // Indica si ya se ingresaron y procesaron datos
		boolean salir = false;            // Controla la salida del menú principal
		
		System.out.println("==============================================");
		System.out.println(" SISTEMA BÁSICO DE CONTROL DE CALIFICACIONES ");
		System.out.println("==============================================");
		
		// ---------------------------------------------------------
		// DO-WHILE
		// Se usa una repetición de postcondición porque se desea
		// pedir al menos una vez la cantidad de estudiantes.
		// Además, se valida que la cantidad sea mayor que cero.
		// ---------------------------------------------------------
		do {
			System.out.print("Ingrese la cantidad de estudiantes: ");
			cantidadEstudiantes = entrada.nextInt();
			
			// SELECCIÓN SIMPLE:
			// Solo actúa si la cantidad es inválida.
			if (cantidadEstudiantes <= 0) {
				System.out.println("Error: la cantidad debe ser mayor que cero.");
			}
			
		} while (cantidadEstudiantes <= 0);
		
		// ---------------------------------------------------------
		// WHILE
		// Repetición condicional para ingresar las notas de todos
		// los estudiantes. Se repite mientras el contador sea menor
		// que la cantidad total de estudiantes.
		// ---------------------------------------------------------
		while (contador < cantidadEstudiantes) {
			System.out.print("Ingrese la nota del estudiante " + (contador + 1) + " (0 a 100): ");
			nota = entrada.nextDouble();
			
			// CONDICIÓN COMPUESTA:
			// Se valida que la nota esté en un rango permitido.
			if (nota < 0 || nota > 100) {
				System.out.println("Nota inválida. Debe estar entre 0 y 100.");
				continue; // Vuelve a pedir la misma nota sin avanzar el contador
			}
			
			// ACUMULADOR:
			// Se suma cada nota válida para luego calcular el promedio.
			sumaNotas += nota;
			
			// SELECCIÓN DOBLE:
			// Clasifica la nota en aprobada o reprobada.
			if (nota >= 70) {
				aprobados++;
			} else {
				reprobados++;
			}
			
			// SELECCIÓN SIMPLE:
			// Detecta el caso particular de nota perfecta.
			if (nota == 100) {
				System.out.println("Observación: calificación perfecta.");
			}
			
			// CONDICIÓN COMPUESTA:
			// Cuenta cuántos estudiantes tienen excelencia.
			if (nota >= 90 && nota <= 100) {
				excelentes++;
			}
			
			// EVALUACIÓN DIRECTA DE BOOLEANO:
			// La condición se calcula primero y luego se evalúa directamente.
			boolean esNotaAlta = nota >= 85;
			if (esNotaAlta) {
				notasAltas++;
			}
			
			// ANIDAMIENTO:
			// Se realiza una clasificación más detallada según la nota.
			if (nota >= 70) {
				if (nota >= 90) {
					System.out.println("Clasificación: aprobado con excelencia.");
				} else {
					System.out.println("Clasificación: aprobado.");
				}
			} else {
				if (nota >= 50) {
					System.out.println("Clasificación: reprobado, pero recuperable.");
				} else {
					System.out.println("Clasificación: reprobado con bajo rendimiento.");
				}
			}
			
			// CONTADOR:
			// Avanza al siguiente estudiante.
			contador++;
		}
		
		// ---------------------------------------------------------
		// CÁLCULO FINAL DEL PROMEDIO
		// ---------------------------------------------------------
		promedio = sumaNotas / cantidadEstudiantes;
		datosProcesados = true;
		
		// ---------------------------------------------------------
		// DO-WHILE + SWITCH
		// Menú principal de consulta. El menú debe mostrarse
		// al menos una vez y repetirse hasta que el usuario
		// seleccione la opción de salida.
		// ---------------------------------------------------------
		do {
			System.out.println("\n============== MENÚ DE CONSULTA ==============");
			System.out.println("1. Mostrar cantidad de aprobados");
			System.out.println("2. Mostrar cantidad de reprobados");
			System.out.println("3. Mostrar promedio general");
			System.out.println("4. Mostrar cantidad de excelentes");
			System.out.println("5. Mostrar cantidad de notas altas");
			System.out.println("6. Mostrar resumen final");
			System.out.println("7. Mostrar tabla de números del 1 al 5");
			System.out.println("8. Salir");
			System.out.print("Seleccione una opción: ");
			
			int opcion = entrada.nextInt();
			
			// SWITCH:
			// Selección múltiple para procesar la opción elegida.
			switch (opcion) {
				case 1:
					// EVALUACIÓN DIRECTA DE BOOLEANO:
					if (datosProcesados) {
						System.out.println("Aprobados: " + aprobados);
					}
					break;
				case 2:
					if (datosProcesados) {
						System.out.println("Reprobados: " + reprobados);
					}
					break;
				case 3:
					if (datosProcesados) {
						System.out.printf("Promedio general: %.2f%n", promedio);
					}
					break;
				case 4:
					if (datosProcesados) {
						System.out.println("Excelentes (90 a 100): " + excelentes);
					}
					break;
				case 5:
					if (datosProcesados) {
						System.out.println("Notas altas (85 o más): " + notasAltas);
					}
					break;
				case 6:
					if (datosProcesados) {
						System.out.println("\n========== RESUMEN FINAL ==========");
						System.out.println("Cantidad de estudiantes: " + cantidadEstudiantes);
						System.out.println("Aprobados: " + aprobados);
						System.out.println("Reprobados: " + reprobados);
						System.out.println("Excelentes: " + excelentes);
						System.out.println("Notas altas: " + notasAltas);
						System.out.printf("Promedio general: %.2f%n", promedio);
						
						// -----------------------------------------
						// IF - ELSE IF - ELSE
						// Clasifica el promedio general del grupo.
						// -----------------------------------------
						int categoriaPromedio;
						
						if (promedio >= 90) {
							categoriaPromedio = 1;
						} else if (promedio >= 80) {
							categoriaPromedio = 2;
						} else if (promedio >= 70) {
							categoriaPromedio = 3;
						} else if (promedio >= 60) {
							categoriaPromedio = 4;
						} else {
							categoriaPromedio = 5;
						}
						
						// SWITCH adicional:
						// Interpreta la categoría del promedio.
						switch (categoriaPromedio) {
							case 1:
								System.out.println("Interpretación del grupo: rendimiento sobresaliente.");
								break;
							case 2:
								System.out.println("Interpretación del grupo: rendimiento muy bueno.");
								break;
							case 3:
								System.out.println("Interpretación del grupo: rendimiento aceptable.");
								break;
							case 4:
								System.out.println("Interpretación del grupo: rendimiento en riesgo.");
								break;
							default:
								System.out.println("Interpretación del grupo: rendimiento deficiente.");
						}
					}
					break;
				case 7:
					System.out.println("Tabla de números del 1 al 5:");
					// FOR:
					// Repetición por contador con número conocido de iteraciones.
					for (int i = 1; i <= 5; i++) {
						System.out.println("Iteración " + i + ": valor = " + i);
					}
					break;
				case 8:
					salir = true;
					System.out.println("Fin del programa.");
					break;
				default:
					System.out.println("Opción no válida.");
			}
			
		} while (!salir);
		
		entrada.close();
	}
}
