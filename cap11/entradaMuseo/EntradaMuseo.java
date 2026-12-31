import java.util.Locale;
import java.util.Scanner;

public class EntradaMuseo {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);  // punto decimal al mostrar
		Scanner entrada = new Scanner(System.in);

		System.out.print("Edad: ");
		int edad = entrada.nextInt();
		System.out.print("Día de la visita: ");
		String dia = entrada.next();
		System.out.print("¿Es socio? (s/n): ");
		boolean socio = entrada.next().equalsIgnoreCase("s");

		if (edad < 0 || edad > 120) {
			System.out.println("Edad no válida.");
		} else {
			double precio;
			if (socio || edad < 6) {
				precio = 0.00;
			} else if (edad < 18) {   // de 6 a 17 años
				precio = 3.00;
			} else if (edad < 65) {   // de 18 a 64 años
				precio = 8.00;
			} else {                  // 65 años o más
				precio = 4.00;
			}

			boolean adulto = edad >= 18 && edad < 65;
			if (adulto && dia.equalsIgnoreCase("martes")) {
				precio = precio / 2;  // si es socio, 0.00 / 2 sigue siendo 0.00
			}
			System.out.printf("Precio de la entrada: %.2f%n", precio);
		}
		entrada.close();
	}
}
