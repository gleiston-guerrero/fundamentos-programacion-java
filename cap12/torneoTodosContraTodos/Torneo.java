import java.util.Scanner;

public class Torneo {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Número de equipos: ");
		int equipos = entrada.nextInt();

		int partidos = 0;
		for (int i = 1; i < equipos; i++) {
			// j empieza en i + 1: evita i contra i y los partidos repetidos
			for (int j = i + 1; j <= equipos; j++) {
				partidos++;
				System.out.println("Partido " + partidos + ": equipo "
						+ i + " contra equipo " + j);
			}
		}
		System.out.println("Total de partidos: " + partidos);
		entrada.close();
	}
}
