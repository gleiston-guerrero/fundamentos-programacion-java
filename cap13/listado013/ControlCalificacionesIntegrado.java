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
		// 8. Repetición con evaluación posterior mediante do-while
		// 9. Repetición por contador con for
		// 10. Contadores y acumuladores
		// 11. Menú de opciones en una aplicación de SI
		// =========================================================
		
		Scanner entrada = new Scanner(System.in);
		
		// ---------------------------------------------------------
		// DECLARACIÓN DE VARIABLES GENERALES DEL PROGRAMA
		// ---------------------------------------------------------
		int cantidadEstudiantes;   // La fija el usuario y se valida
		int contador = 0;          // Estudiantes con nota ya aceptada
		int aprobados = 0;         // Nota de 70 o más
		int reprobados = 0;        // Nota menor que 70
		int excelentes = 0;        // También cuentan como aprobados
		int notasAltas = 0;        // 85 o más: incluye las excelentes
		double sumaNotas = 0;      // Empieza en 0 porque es el neutro de la suma
		double promedio = 0;       // Válido si datosProcesados es true
		double nota;               // Se reemplaza en cada vuelta
		boolean datosProcesados = false; // Pasa a true en cuanto se ha calculado el promedio del grupo
		boolean salir = false;            // La opción 8 del menú la cambia a true y el ciclo termina
		
		System.out.println("==============================================");
		System.out.println(" SISTEMA BÁSICO DE CONTROL DE CALIFICACIONES ");
		System.out.println("==============================================");
		
		// ---------------------------------------------------------
		// DO-WHILE
		// Se usa una evaluación posterior porque se desea
		// pedir al menos una vez la cantidad de estudiantes.
		// Además, se valida que la cantidad sea mayor que cero.
		// ---------------------------------------------------------
		do {
			System.out.print("Ingrese la cantidad de estudiantes: ");
			// Se lee dentro del ciclo para poder pedirla otra vez
			cantidadEstudiantes = entrada.nextInt();
			
			// SELECCIÓN SIMPLE:
			// No hace falta else: si la cantidad es válida, el ciclo termina.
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
			// Se usa || porque basta incumplir un límite para rechazar la nota.
			if (nota < 0 || nota > 100) {
				System.out.println("Nota inválida. Debe estar entre 0 y 100.");
				continue; // Vuelve a pedir la misma nota sin avanzar el contador
			}
			
			// ACUMULADOR:
			// Va después de validar: una nota de 900 alteraría todo el promedio.
			sumaNotas += nota;
			
			// SELECCIÓN DOBLE:
			// Cada nota cae en una sola rama: ninguna queda sin contar.
			if (nota >= 70) {
				aprobados++;
			} else {
				reprobados++;
			}
			
			// SELECCIÓN SIMPLE:
			// Comparar double con == es seguro aquí porque 100 se guarda exacto.
			if (nota == 100) {
				System.out.println("Observación: calificación perfecta.");
			}
			
			// CONDICIÓN COMPUESTA:
			// El 100 ya se validó; se repite para leer la regla completa.
			if (nota >= 90 && nota <= 100) {
				excelentes++;
			}
			
			// EVALUACIÓN DIRECTA DE BOOLEANO:
			// El nombre explica la regla; sobra escribir == true.
			boolean esNotaAlta = nota >= 85;
			if (esNotaAlta) {
				notasAltas++;
			}
			
			// ANIDAMIENTO:
			// La segunda pregunta depende de la primera respuesta.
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
			// Sin esta línea el ciclo nunca terminaría.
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
			// Conviene switch porque se compara un entero con valores fijos.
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
						// El orden importa: 95 también cumple >= 80.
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
						// La categoría separa el cálculo del texto.
						// Para cambiar un mensaje no hay que tocar los límites.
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
