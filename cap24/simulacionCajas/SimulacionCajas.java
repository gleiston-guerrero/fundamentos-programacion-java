import java.util.Locale;
import java.util.Random;

public class SimulacionCajas {
	record Parametros(double probabilidad, int minimo, int maximo,
			int minutos) {}

	// Simula una jornada y devuelve la espera media, en minutos
	static double esperaMedia(int cajas, Parametros p, Random azar) {
		int[] libreDesde = new int[cajas];  // minuto en que se libera
		long esperaTotal = 0;
		int clientes = 0;
		for (int minuto = 0; minuto < p.minutos(); minuto++) {
			if (azar.nextDouble() >= p.probabilidad()) {
				continue;  // en este minuto no llega nadie
			}
			int elegida = 0;
			for (int c = 1; c < cajas; c++) {
				if (libreDesde[c] < libreDesde[elegida]) {
					elegida = c;
				}
			}
			// si la caja sigue ocupada, el cliente espera a que se libere
			int inicio = Math.max(minuto, libreDesde[elegida]);
			// nextInt excluye el límite superior: por eso se suma 1
			int atencion = azar.nextInt(p.minimo(), p.maximo() + 1);
			libreDesde[elegida] = inicio + atencion;
			esperaTotal += inicio - minuto;
			clientes++;
		}
		return clientes == 0 ? 0 : (double) esperaTotal / clientes;
	}

	public static void main(String[] args) {
		Parametros tienda = new Parametros(0.3, 3, 8, 480);
		int jornadas = 1000;
		for (int cajas = 1; cajas <= 4; cajas++) {
			Random azar = new Random(2027);  // semilla fija
			double suma = 0;
			double peor = 0;
			for (int j = 0; j < jornadas; j++) {
				double espera = esperaMedia(cajas, tienda, azar);
				suma += espera;
				peor = Math.max(peor, espera);
			}
			System.out.printf(Locale.ROOT,
					"%d caja(s): media %6.2f min, peor jornada %6.2f min%n",
					cajas, suma / jornadas, peor);
		}
	}
}
