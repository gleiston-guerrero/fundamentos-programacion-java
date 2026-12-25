import java.util.Random;
import java.util.Scanner;

public class Dados {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // Controla la repetición del juego.
		
		while (continuar) { // Ejecuta una partida cada vez.
			int dado1 = aleatorio.nextInt(6) + 1; // Genera el valor del primer dado.
			int dado2 = aleatorio.nextInt(6) + 1; // Genera el valor del segundo dado.
			int suma = dado1 + dado2; // Calcula la suma total.
			
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║                 DADOS                ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.println(dibujarDado(dado1));
			System.out.println(dibujarDado(dado2));
			System.out.println("Suma obtenida: " + suma);
			
			if (dado1 == dado2) { // Evalúa si se obtuvo pareja.
				System.out.println("¡Ha salido una pareja!");
			}
			
			if (suma == 7 || suma == 11) { // Evalúa una suma especial.
				System.out.println("Resultado especial: suma afortunada.");
			}
			
			System.out.print("¿Lanzar de nuevo? (s/n): "); // Pregunta si se repite.
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // Decide continuidad.
		}
		
		System.out.println("Fin del juego de dados."); // Despedida.
		entrada.close();
	}
	
	public static String dibujarDado(int valor) {
		String[] caras = {
			"", // Deja vacía la posición cero para usar índices de 1 a 6.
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
