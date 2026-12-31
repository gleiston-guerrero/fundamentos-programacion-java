import java.util.Locale;
import java.util.Scanner;

public class OcupacionSalas {
	public static void main(String[] args) {
		final int SALAS = 3;
		final int DIAS = 5;
		final int HORAS_POR_DIA = 10;    // horas disponibles de cada sala
		Locale.setDefault(Locale.US);    // punto decimal al mostrar
		Scanner entrada = new Scanner(System.in);

		int total = 0;
		int mayor = -1;                  // menor que cualquier suma posible
		int salaMayor = 0;
		for (int sala = 1; sala <= SALAS; sala++) {
			int horasSala = 0;           // se reinicia para cada sala
			for (int dia = 1; dia <= DIAS; dia++) {
				System.out.print("Sala " + sala + ", día " + dia + ": ");
				horasSala += entrada.nextInt();
			}
			double ocupacion = 100.0 * horasSala / (DIAS * HORAS_POR_DIA);
			System.out.printf("Sala %d: %d horas (%.0f %%)%n",
					sala, horasSala, ocupacion);
			total += horasSala;
			if (horasSala > mayor) {
				mayor = horasSala;
				salaMayor = sala;
			}
		}
		System.out.println("Total de horas: " + total);
		System.out.println("Sala más usada: " + salaMayor);
		entrada.close();
	}
}
