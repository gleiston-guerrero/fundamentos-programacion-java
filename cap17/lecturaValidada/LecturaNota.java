import java.util.Scanner;

public class LecturaNota {
	static double leerNota(Scanner entrada) {
		while (true) {  // termina con return cuando la nota es válida
			System.out.print("Nota (0 a 10): ");
			String texto = entrada.nextLine().trim();
			try {
				double nota = Double.parseDouble(texto);
				if (nota >= 0 && nota <= 10) {
					return nota;
				}
				System.out.println("La nota debe estar entre 0 y 10.");
			} catch (NumberFormatException e) {
				// el texto se muestra para que el usuario vea qué corregir
				System.out.println(texto + " no es un número. Use punto decimal.");
			}
		}
	}

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		double nota = leerNota(entrada);
		System.out.println("Nota registrada: " + nota);
	}
}
