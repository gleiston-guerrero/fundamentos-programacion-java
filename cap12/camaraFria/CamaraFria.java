import java.util.Locale;
import java.util.Scanner;

public class CamaraFria {
	public static void main(String[] args) {
		final double MINIMA = 2.0;
		final double MAXIMA = 8.0;
		final int LIMITE = 3;    // horas seguidas que obligan a retirar el lote
		Locale.setDefault(Locale.US);  // punto decimal al leer y al mostrar
		Scanner entrada = new Scanner(System.in);

		System.out.print("Horas registradas: ");
		int horas = entrada.nextInt();

		int fuera = 0;           // horas fuera de rango en total
		int racha = 0;           // horas seguidas fuera de rango hasta ahora
		int rachaMayor = 0;      // la racha más larga encontrada
		for (int h = 1; h <= horas; h++) {
			System.out.print("Temperatura de la hora " + h + ": ");
			double temperatura = entrada.nextDouble();
			if (temperatura < MINIMA || temperatura > MAXIMA) {
				fuera++;
				racha++;
				if (racha > rachaMayor) {
					rachaMayor = racha;
				}
			} else {
				racha = 0;       // una lectura normal corta la racha
			}
		}

		System.out.println("Horas fuera de rango: " + fuera);
		System.out.println("Racha más larga: " + rachaMayor);
		// decide la racha mayor, no el total de horas fuera de rango
		System.out.println(rachaMayor >= LIMITE
				? "Retirar el lote." : "Lote conforme.");
		entrada.close();
	}
}
