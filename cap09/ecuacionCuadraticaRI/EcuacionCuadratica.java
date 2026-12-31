import java.util.Locale;
import java.util.Scanner;

public class EcuacionCuadratica {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);  // punto decimal al leer y mostrar
		Scanner sc = new Scanner(System.in);
	
		System.out.print("Ingrese el valor de a: ");
		double a = sc.nextDouble();
		System.out.print("Ingrese el valor de b: ");
		double b = sc.nextDouble();
		System.out.print("Ingrese el valor de c: ");
		double c = sc.nextDouble();
	
		// Validación de "modelo cuadrático" (a == 0).
		if (a == 0.0) {
			System.out.println("No es una ecuación cuadrática.");
			sc.close();
			return;  // termina main en este punto
		}
	
		double discriminante = (b * b) - (4.0 * a * c);
	
		if (discriminante > 0.0) {
			double x1 = (-b + Math.sqrt(discriminante)) / (2.0 * a);
			double x2 = (-b - Math.sqrt(discriminante)) / (2.0 * a);
			System.out.println("La ecuación tiene dos raíces reales diferentes:");
			System.out.println("x1 = " + x1);
			System.out.println("x2 = " + x2);
		} else if (discriminante == 0.0) {
			double x = (-b) / (2.0 * a);
			System.out.println("La ecuación tiene una raíz real doble:");
			System.out.println("x = " + x);
		} else {
			// Caso adicional frecuente en implementación: raíces complejas (no siempre tratado en pseudocódigo básico).
			double parteReal = (-b) / (2.0 * a);
			double parteImaginaria = Math.sqrt(-discriminante) / (2.0 * a);
			System.out.println("La ecuación tiene dos raíces complejas conjugadas:");
			System.out.println("x1 = " + parteReal + " + " + parteImaginaria + "i");
			System.out.println("x2 = " + parteReal + " - " + parteImaginaria + "i");
		}
	
		sc.close();
	}
}
