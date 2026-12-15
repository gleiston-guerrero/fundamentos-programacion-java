import java.util.Scanner;

public class IntegracionNotas {
	
	public static double leerNota(Scanner sc, String nombreEvaluacion) {
		System.out.print("Ingrese la nota de " + nombreEvaluacion + ": ");
		return sc.nextDouble();
	}
	
	public static boolean esNotaValida(double nota) {
		return nota >= 0.0 && nota <= 10.0;
	}
	
	public static double calcularPromedio(double n1, double n2) {
		return (n1 + n2) / 2.0;
	}
	
	public static void mostrarResultado(double promedio) {
		System.out.println("Promedio final: " + promedio);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double notaUno = leerNota(sc, "Primer Parcial");
		double notaDos = leerNota(sc, "Segundo Parcial");
		
		if (esNotaValida(notaUno) && esNotaValida(notaDos)) {
			double promedio = calcularPromedio(notaUno, notaDos);
			mostrarResultado(promedio);
		} else {
			System.out.println("Existen notas fuera del rango permitido.");
		}
		
		sc.close();
	}
}
