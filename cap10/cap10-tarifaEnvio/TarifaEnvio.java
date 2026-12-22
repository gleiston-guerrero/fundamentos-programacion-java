import java.util.Locale;
import java.util.Scanner;

public class TarifaEnvio {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);  // punto decimal al mostrar
		Scanner entrada = new Scanner(System.in);
		System.out.print("Zona de destino (1 a 5): ");
		int zona = entrada.nextInt();

		double tarifa = switch (zona) {
			case 1, 2 -> 3.50;
			case 3 -> 5.00;
			case 4, 5 -> 8.00;
			default -> -1.0;   // -1 marca una zona inexistente
		};
		if (tarifa < 0) {
			System.out.println("Zona no válida.");
		} else {
			System.out.printf("Tarifa de envío: %.2f%n", tarifa);
		}
		entrada.close();
	}
}
