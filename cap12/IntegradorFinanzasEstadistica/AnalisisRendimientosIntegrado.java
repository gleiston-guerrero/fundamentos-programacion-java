import java.util.Scanner;

public class AnalisisRendimientosIntegrado {
	public static void main(String[] args) {
		// =========================================================
		// EJERCICIO INTEGRADOR DE ESTRUCTURAS DE CONTROL
		// ORIENTADO A FINANZAS Y ESTADÍSTICA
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
		// 10. Contadores, acumuladores, máximo y mínimo
		// 11. Menú de consulta en una aplicación financiera
		// =========================================================
		
		Scanner entrada = new Scanner(System.in);
		// ---------------------------------------------------------
		// DECLARACIÓN DE VARIABLES GENERALES
		// ---------------------------------------------------------
		int cantidadPeriodos;      // Total de periodos a analizar
		int contador = 0;          // Control principal del ciclo while
		int ganancias = 0;         // Cuenta periodos con rendimiento positivo
		int perdidas = 0;          // Cuenta periodos con rendimiento negativo
		int estables = 0;          // Cuenta periodos con rendimiento igual a cero
		int sobresalientes = 0;    // Rendimientos muy altos
		int criticos = 0;          // Rendimientos muy bajos
		double rendimiento;        // Valor de rendimiento ingresado
		double sumaRendimientos = 0; // Acumulador para el promedio
		double promedio = 0;       // Promedio general de rendimientos
		double maximo = 0;         // Mayor rendimiento registrado
		double minimo = 0;         // Menor rendimiento registrado
		boolean primerDato = true; // Permite inicializar máximo y mínimo
		boolean datosProcesados = false; // Indica si ya se procesaron datos
		boolean salir = false;     // Controla la salida del menú
		
		System.out.println("======================================================");
		System.out.println(" SISTEMA BÁSICO DE ANÁLISIS DE RENDIMIENTOS FINANCIEROS ");
		System.out.println("======================================================");
		
		// ---------------------------------------------------------
		// DO-WHILE
		// Solicita al menos una vez la cantidad de periodos.
		// Se valida que sea un entero positivo.
		// ---------------------------------------------------------
		do {
			System.out.print("Ingrese la cantidad de periodos a analizar: ");
			cantidadPeriodos = entrada.nextInt();
			// SELECCIÓN SIMPLE:
			// Solo reacciona cuando la cantidad es inválida.
			if (cantidadPeriodos <= 0) {
				System.out.println("Error: la cantidad debe ser mayor que cero.");
			}
			
		} while (cantidadPeriodos <= 0);
		
		// ---------------------------------------------------------
		// WHILE
		// Permite ingresar los rendimientos de todos los periodos.
		// ---------------------------------------------------------
		while (contador < cantidadPeriodos) {
			System.out.print("Ingrese el rendimiento del periodo " + (contador + 1) + " (entre -100 y 100): ");
			rendimiento = entrada.nextDouble();
			// CONDICIÓN COMPUESTA:
			// Se valida que el rendimiento esté dentro de un rango razonable.
			if (rendimiento < -100 || rendimiento > 100) {
				System.out.println("Dato inválido. El rendimiento debe estar entre -100 y 100.");
				continue; // Repite el mismo periodo sin aumentar el contador
			}
			
			// ACUMULADOR:
			// Se suma el rendimiento válido para calcular el promedio.
			sumaRendimientos += rendimiento;
			
			// INICIALIZACIÓN DE MÁXIMO Y MÍNIMO CON EL PRIMER DATO
			if (primerDato) {
				maximo = rendimiento;
				minimo = rendimiento;
				primerDato = false;
			}
			// SELECCIÓN SIMPLE:
			// Actualiza máximo y mínimo cuando corresponde.
			if (rendimiento > maximo) {
				maximo = rendimiento;
			}
			if (rendimiento < minimo) {
				minimo = rendimiento;
			}
			
			// SELECCIÓN DOBLE + ANIDAMIENTO:
			// Clasifica el rendimiento como ganancia o pérdida.
			if (rendimiento > 0) {
				ganancias++;
				
				if (rendimiento >= 15) {
					sobresalientes++;
					System.out.println("Clasificación: ganancia sobresaliente.");
				} else {
					System.out.println("Clasificación: ganancia moderada.");
				}
			} else {
				if (rendimiento < 0) {
					perdidas++;
					
					if (rendimiento <= -10) {
						criticos++;
						System.out.println("Clasificación: pérdida crítica.");
					} else {
						System.out.println("Clasificación: pérdida moderada.");
					}
				} else {
					estables++;
					System.out.println("Clasificación: periodo estable.");
				}
			}
			
			// EVALUACIÓN DIRECTA DE BOOLEANO:
			// Determina si el rendimiento pertenece a una zona de bajo riesgo.
			boolean bajoRiesgo = rendimiento >= -2 && rendimiento <= 5;
			if (bajoRiesgo) {
				System.out.println("Observación: rendimiento dentro de zona de bajo riesgo.");
			}
			// SELECCIÓN SIMPLE:
			// Detecta un caso financiero especial.
			if (rendimiento == 0) {
				System.out.println("Observación: no hubo variación en el periodo.");
			}
			
			contador++;
		}
		
		// ---------------------------------------------------------
		// CÁLCULO FINAL DEL PROMEDIO
		// ---------------------------------------------------------
		promedio = sumaRendimientos / cantidadPeriodos;
		datosProcesados = true;
		// ---------------------------------------------------------
		// DO-WHILE + SWITCH
		// Menú principal de consulta de resultados.
		// ---------------------------------------------------------
		do {
			System.out.println("\n================ MENÚ DE CONSULTA ================");
			System.out.println("1. Mostrar cantidad de periodos con ganancia");
			System.out.println("2. Mostrar cantidad de periodos con pérdida");
			System.out.println("3. Mostrar cantidad de periodos estables");
			System.out.println("4. Mostrar promedio general de rendimiento");
			System.out.println("5. Mostrar rendimiento máximo y mínimo");
			System.out.println("6. Mostrar cantidad de rendimientos sobresalientes y críticos");
			System.out.println("7. Mostrar resumen interpretativo");
			System.out.println("8. Mostrar tabla de índices de periodos");
			System.out.println("9. Salir");
			System.out.print("Seleccione una opción: ");
			
			int opcion = entrada.nextInt();
			
			switch (opcion) {
				case 1:
					if (datosProcesados) {
						System.out.println("Periodos con ganancia: " + ganancias);
					}
					break;
				case 2:
					if (datosProcesados) {
						System.out.println("Periodos con pérdida: " + perdidas);
					}
					break;
				case 3:
					if (datosProcesados) {
						System.out.println("Periodos estables: " + estables);
					}
					break;
				case 4:
					if (datosProcesados) {
						System.out.printf("Promedio general de rendimiento: %.2f%%%n", promedio);
					}
					break;
				case 5:
					if (datosProcesados) {
						System.out.printf("Rendimiento máximo: %.2f%%%n", maximo);
						System.out.printf("Rendimiento mínimo: %.2f%%%n", minimo);
					}
					break;
				case 6:
					if (datosProcesados) {
						System.out.println("Rendimientos sobresalientes: " + sobresalientes);
						System.out.println("Rendimientos críticos: " + criticos);
					}
					break;
				case 7:
					if (datosProcesados) {
						System.out.println("\n========== RESUMEN INTERPRETATIVO ==========");
						System.out.println("Cantidad de periodos analizados: " + cantidadPeriodos);
						System.out.println("Ganancias: " + ganancias);
						System.out.println("Pérdidas: " + perdidas);
						System.out.println("Estables: " + estables);
						System.out.println("Sobresalientes: " + sobresalientes);
						System.out.println("Críticos: " + criticos);
						System.out.printf("Promedio: %.2f%%%n", promedio);
						System.out.printf("Máximo: %.2f%%%n", maximo);
						System.out.printf("Mínimo: %.2f%%%n", minimo);
						// -----------------------------------------
						// IF - ELSE IF - ELSE: las condiciones se evalúan de mayor a menor umbral
						// Clasifica el promedio financiero general.
						// -----------------------------------------
						int categoriaPromedio;
						
						if (promedio >= 12) {
							categoriaPromedio = 1;
						} else if (promedio >= 5) {
							categoriaPromedio = 2;
						} else if (promedio >= 0) {
							categoriaPromedio = 3;
						} else if (promedio >= -5) {
							categoriaPromedio = 4;
						} else {
							categoriaPromedio = 5;
						}
						
						// SWITCH adicional:
						// Interpreta la categoría del promedio.
						System.out.print("Interpretación: ");
						switch (categoriaPromedio) {
							case 1:
								System.out.println("rendimiento financiero sobresaliente.");
								break;
							case 2:
								System.out.println("rendimiento financiero favorable.");
								break;
							case 3:
								System.out.println("rendimiento financiero estable.");
								break;
							case 4:
								System.out.println("rendimiento financiero en riesgo.");
								break;
							default:
								System.out.println("rendimiento financiero desfavorable.");
						}
					}
					break;
				case 8:
					System.out.println("Tabla de índices de periodos:");
					
					// FOR:
					// Repetición por contador con un número conocido de iteraciones.
					for (int i = 1; i <= cantidadPeriodos; i++) {
						System.out.println("Periodo " + i);
					}
					break;
				case 9: // activa la bandera que termina el ciclo do-while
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
