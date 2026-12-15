import java.util.Scanner;

public class ClasificacionEdades {
	
	public static int leerEdad(Scanner sc) {  // usa el Scanner de main
		System.out.print("Ingrese la edad: ");
		return sc.nextInt();  // devuelve el dato sin guardarlo
	}
	
	public static boolean esEdadValida(int edad) {
		return edad >= 0 && edad <= 120;
	}
	
	public static String calcularCategoria(int edad) {
		if (edad < 12) {
			return "Ninez";
		} else if (edad < 18) {
			return "Adolescencia";
		} else if (edad < 65) {
			return "Adultez";
		} else {
			return "Adulto mayor";
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int edad = leerEdad(sc);
		
		if (esEdadValida(edad)) {
			System.out.println("Categoría: " + calcularCategoria(edad));
		} else {
			System.out.println("Edad fuera de rango.");
		}
		sc.close();
	}
}
