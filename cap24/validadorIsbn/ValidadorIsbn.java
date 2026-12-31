import java.util.Scanner;

public class ValidadorIsbn {
	// Calcula el dígito de control a partir de los doce primeros dígitos
	static int digitoControl(String doceDigitos) {
		int suma = 0;
		for (int i = 0; i < 12; i++) {
			int digito = doceDigitos.charAt(i) - '0';  // valor numérico
			int peso = (i % 2 == 0) ? 1 : 3;
			suma += digito * peso;
		}
		return (10 - suma % 10) % 10;  // el segundo % convierte 10 en 0
	}

	static String diagnosticar(String texto) {
		String isbn = texto.replace("-", "").replace(" ", "");
		if (!isbn.matches("[0-9]{13}")) {
			return "Formato no válido: se esperan 13 dígitos.";
		}
		if (!isbn.startsWith("978") && !isbn.startsWith("979")) {
			return "Prefijo no válido: debe ser 978 o 979.";
		}
		int esperado = digitoControl(isbn.substring(0, 12));
		int recibido = isbn.charAt(12) - '0';
		if (esperado != recibido) {
			return "Dígito de control incorrecto: se esperaba "
					+ esperado + ".";
		}
		return "ISBN válido.";
	}

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("ISBN: ");
		System.out.println(diagnosticar(entrada.nextLine()));
		entrada.close();
	}
}
