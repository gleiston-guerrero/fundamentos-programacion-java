import java.util.Scanner;

public class DigitoVerificador {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Número con su dígito verificador: ");
		long numero = entrada.nextLong();

		if (numero <= 0) {
			System.out.println("El número debe ser positivo.");
		} else {
			int suma = 0;
			boolean duplicar = false;    // el último dígito no se duplica
			long resto = numero;
			while (resto > 0) {
				int digito = (int) (resto % 10);
				if (duplicar) {
					digito *= 2;
					if (digito > 9) {
						digito -= 9;     // 16 se convierte en 1 + 6 = 7
					}
				}
				suma += digito;
				duplicar = !duplicar;    // alterna en cada vuelta
				resto /= 10;
			}

			if (suma % 10 == 0) {
				System.out.println("Número válido (suma " + suma + ").");
			} else {
				System.out.println("Número no válido (suma " + suma + ").");
			}
		}
		entrada.close();
	}
}
