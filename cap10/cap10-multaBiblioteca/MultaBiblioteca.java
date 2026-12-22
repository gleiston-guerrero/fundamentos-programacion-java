import java.util.Locale;
import java.util.Scanner;

public class MultaBiblioteca {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);  // punto decimal al mostrar
		Scanner entrada = new Scanner(System.in);

		System.out.print("Días de retraso: ");
		int diasRetraso = entrada.nextInt();
		System.out.print("¿Es estudiante? (1 = sí, 0 = no): ");
		int codigo = entrada.nextInt();
		boolean estudiante = (codigo == 1);

		if (diasRetraso < 0) {                // selección doble
			System.out.println("Dato no válido.");
		} else {
			double tarifaDiaria;
			if (estudiante) {                 // anidamiento
				if (diasRetraso > 30) {       // cadena else if
					tarifaDiaria = 1.00;
				} else if (diasRetraso > 7) {
					tarifaDiaria = 0.50;
				} else {
					tarifaDiaria = 0.25;
				}
			} else {
				tarifaDiaria = 1.50;
			}
			double multa = diasRetraso * tarifaDiaria;
			System.out.printf("Multa: %.2f%n", multa);
			if (multa > 15.00) {              // selección simple
				System.out.println("Préstamos suspendidos.");
			}
		}
		entrada.close();
	}
}
