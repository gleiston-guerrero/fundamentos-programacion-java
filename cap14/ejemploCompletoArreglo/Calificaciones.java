import java.util.Scanner;
public class Calificaciones {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Ingrese la cantidad de estudiantes: ");
		int n = sc.nextInt();
		double[] notas = new double[n];
		double suma = 0;
		// Ingreso de datos
		for (int i = 0; i < n; i++) {
			System.out.print("Nota " + (i + 1) + ": ");
			notas[i] = sc.nextDouble();
			// Validación básica
			if (notas[i] < 0 || notas[i] > 100) {
				System.out.println("Nota inválida.");
				i--; // Repetir ingreso
				continue;  // pasa a la siguiente vuelta sin sumar
			}
			
			suma += notas[i];
		}
		// Cálculo del promedio
		double promedio = suma / n;
		System.out.println("Promedio: " + promedio);
	}
}
