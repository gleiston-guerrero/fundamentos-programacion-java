import java.util.Scanner;

public class LecturaValidada {
	public static void main(String[] args) {
		final int MAX_INTENTOS = 3;
		Scanner entrada = new Scanner(System.in);

		int asistentes = 0;
		int intentos = 0;
		boolean valido = false;
		while (!valido && intentos < MAX_INTENTOS) {
			System.out.print("Asistentes (de 1 a 200): ");
			intentos++;
			if (entrada.hasNextInt()) {
				asistentes = entrada.nextInt();
				valido = asistentes >= 1 && asistentes <= 200;
				if (!valido) {
					System.out.println("Fuera de rango.");
				}
			} else {
				// next() retira del teclado el texto que no es un número
				System.out.println("No es un entero: " + entrada.next());
			}
		}

		if (valido) {
			System.out.println("Reserva para " + asistentes + " personas.");
		} else {
			System.out.println("Demasiados intentos. Fin del programa.");
		}
		entrada.close();
	}
}
