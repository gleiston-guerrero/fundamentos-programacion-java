import java.util.Locale;
import java.util.Scanner;

public class Calculadora {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);  // punto decimal al leer y al mostrar
		Scanner entrada = new Scanner(System.in);

		System.out.print("Operación (por ejemplo, 7.5 * 2): ");
		double a = entrada.nextDouble();
		char operador = entrada.next().charAt(0);
		double b = entrada.nextDouble();

		double resultado = 0;
		String error = "";    // una cadena vacía indica que no hubo error
		switch (operador) {
			case '+' -> resultado = a + b;
			case '-' -> resultado = a - b;
			case '*' -> resultado = a * b;
			case '/' -> {
				if (b == 0) {
					error = "No se puede dividir entre cero.";
				} else {
					resultado = a / b;
				}
			}
			default -> error = "Operador no reconocido: " + operador;
		}

		if (error.isEmpty()) {
			System.out.printf("Resultado: %.2f%n", resultado);
		} else {
			System.out.println(error);
		}
		entrada.close();
	}
}
