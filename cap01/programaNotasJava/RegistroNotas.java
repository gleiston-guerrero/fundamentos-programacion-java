import java.util.Scanner;

public class RegistroNotas {
	// Llena los arreglos recibidos: los cambios se ven en main
	public static void leerDatos(Scanner scanner, String[] nombres, double[][] notas) {
		for (int i = 0; i < nombres.length; i++) {
			System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
			nombres[i] = scanner.next();  // next() lee una sola palabra
			// notas[i].length es el número de evaluaciones de la fila i
			for (int j = 0; j < notas[i].length; j++) {
				double nota;
				do {  // repite la lectura hasta que la nota sea válida
					System.out.print("Ingrese la nota " + (j + 1) + " de " + nombres[i] + ": ");
					nota = scanner.nextDouble();
					if (nota < 0 || nota > 10) {
						System.out.println("Nota invalida. Debe estar entre 0 y 10.");
					}
				} while (nota < 0 || nota > 10);
				
				notas[i][j] = nota;
			}
		}
	}
	
	public static double calcularPromedio(double[] notasEstudiante) {
		double suma = 0;
		for (int i = 0; i < notasEstudiante.length; i++) {
			suma += notasEstudiante[i];
		}
		return suma / notasEstudiante.length;
	}
	
	public static boolean estaAprobado(double promedio) {
		return promedio >= 7.0;  // la comparación ya es true o false
	}
	
	public static void mostrarReporte(String[] nombres, double[][] notas) {
		double[] promedios = new double[nombres.length];
		int cantidadAprobados = 0;
		double mayorPromedio = -1;  // menor que cualquier nota válida
		String nombreMayorPromedio = "";
		// \n dentro del texto agrega una línea en blanco
		System.out.println("\n--- REPORTE FINAL ---");
		
		for (int i = 0; i < nombres.length; i++) {
			promedios[i] = calcularPromedio(notas[i]);
			boolean aprobado = estaAprobado(promedios[i]);
			
			if (aprobado) {
				cantidadAprobados++;
			}
			
			if (promedios[i] > mayorPromedio) {
				mayorPromedio = promedios[i];
				nombreMayorPromedio = nombres[i];
			}
			// (aprobado ? a : b) elige uno de los dos textos
			System.out.println("Estudiante: " + nombres[i]);
			System.out.println("Promedio: " + promedios[i]);
			System.out.println("Estado: " + (aprobado ? "Aprobado" : "Reprobado"));
			System.out.println();
		}
		
		System.out.println("Cantidad de aprobados: " + cantidadAprobados);
		System.out.println("Mayor promedio: " + mayorPromedio);
		System.out.println("Estudiante con mayor promedio: " + nombreMayorPromedio);
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int cantidadEstudiantes;
		int cantidadEvaluaciones;
		
		System.out.print("Ingrese la cantidad de estudiantes: ");
		cantidadEstudiantes = scanner.nextInt();
		
		System.out.print("Ingrese la cantidad de evaluaciones: ");
		cantidadEvaluaciones = scanner.nextInt();
		// Los arreglos se crean con el tamaño que indicó el usuario
		String[] nombres = new String[cantidadEstudiantes];
		double[][] notas = new double[cantidadEstudiantes][cantidadEvaluaciones];
		
		leerDatos(scanner, nombres, notas);
		mostrarReporte(nombres, notas);
		
		scanner.close();
	}
}
