import java.util.Random;
import java.util.Scanner;

public class Dados {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // empieza en true para jugar al menos una vez
		
		while (continuar) { // cada vuelta es un lanzamiento
			int dado1 = aleatorio.nextInt(6) + 1; // nextInt(6) da de 0 a 5; se suma 1
			int dado2 = aleatorio.nextInt(6) + 1;
			int suma = dado1 + dado2; // el 7 es la suma más probable
			
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║                 DADOS                ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.println(dibujarDado(dado1));
			System.out.println(dibujarDado(dado2));
			System.out.println("Suma obtenida: " + suma);
			
			if (dado1 == dado2) { // la suma es par: excluye el caso siguiente
				System.out.println("¡Ha salido una pareja!");
			}
			
			if (suma == 7 || suma == 11) { // sumas impares: nunca son una pareja
				System.out.println("Resultado especial: suma afortunada.");
			}
			
			System.out.print("¿Lanzar de nuevo? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		System.out.println("Fin del juego de dados.");
		entrada.close();
	}
	
	public static String dibujarDado(int valor) {
		String[] caras = {
			"", // posición 0 sin uso: evita restar 1
			"┌───────┐\n│       │\n│   ●   │\n│       │\n└───────┘", // Cara 1.
			"┌───────┐\n│ ●     │\n│       │\n│     ● │\n└───────┘", // Cara 2.
			"┌───────┐\n│ ●     │\n│   ●   │\n│     ● │\n└───────┘", // Cara 3.
			"┌───────┐\n│ ●   ● │\n│       │\n│ ●   ● │\n└───────┘", // Cara 4.
			"┌───────┐\n│ ●   ● │\n│   ●   │\n│ ●   ● │\n└───────┘", // Cara 5.
			"┌───────┐\n│ ●   ● │\n│ ●   ● │\n│ ●   ● │\n└───────┘"  // Cara 6.
		};
		return caras[valor];
	}
}
