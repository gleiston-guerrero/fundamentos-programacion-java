import java.util.Locale;
import java.util.Scanner;

public class LecturasSensor {
	public static void main(String[] args) {
		final double ALARMA = 80.0;
		final int MAXIMO = 10;
		Locale.setDefault(Locale.US);  // punto decimal al leer y al mostrar
		Scanner entrada = new Scanner(System.in);

		double suma = 0;
		int validas = 0;
		for (int i = 1; i <= MAXIMO; i++) {
			System.out.print("Lectura " + i + ": ");
			double lectura = entrada.nextDouble();
			if (lectura < 0) {
				System.out.println("Fallo del sensor; se descarta.");
				continue;    // pasa a la lectura siguiente
			}
			if (lectura > ALARMA) {
				System.out.println("ALARMA: temperatura de " + lectura);
				break;       // abandona el ciclo
			}
			suma += lectura;
			validas++;
		}

		if (validas > 0) {
			System.out.printf("Promedio de %d lecturas: %.1f%n",
					validas, suma / validas);
		} else {
			System.out.println("No hubo lecturas válidas.");
		}
		entrada.close();
	}
}
