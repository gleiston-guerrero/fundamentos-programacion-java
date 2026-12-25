import java.math.BigDecimal;
import java.util.Scanner;

public class RepartoCuenta {
	// Lo que paga cada persona, en centavos; la suma es exactamente el total
	static long[] repartir(long totalCentavos, int personas) {
		if (totalCentavos < 0 || personas <= 0) {
			throw new IllegalArgumentException("Cantidades fuera de rango.");
		}
		long base = totalCentavos / personas;       // parte común
		long sobrantes = totalCentavos % personas;  // centavos por repartir
		long[] partes = new long[personas];
		for (int i = 0; i < personas; i++) {
			partes[i] = (i < sobrantes) ? base + 1 : base;
		}
		return partes;
	}

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Total de la cuenta: ");
		String textoTotal = entrada.next();
		System.out.print("Número de personas: ");
		String textoPersonas = entrada.next();
		try {
			// 100.00 pasa a ser 10000; con más de dos decimales, excepción
			BigDecimal total = new BigDecimal(textoTotal);
			long centavos = total.movePointRight(2).longValueExact();
			int personas = Integer.parseInt(textoPersonas);
			long[] partes = repartir(centavos, personas);
			for (int i = 0; i < partes.length; i++) {
				BigDecimal pago = BigDecimal.valueOf(partes[i], 2);
				System.out.println("Persona " + (i + 1) + ": " + pago);
			}
		} catch (IllegalArgumentException | ArithmeticException e) {
			System.out.println("Datos no válidos.");
		}
		entrada.close();
	}
}
