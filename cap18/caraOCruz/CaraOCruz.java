import java.util.Random;
import java.util.Scanner;

public class CaraOCruz {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // Controla la repetición del juego.
		int aciertos = 0; // Cuenta aciertos del jugador.
		int fallos = 0; // Cuenta fallos del jugador.
		
		while (continuar) { // Repite rondas del juego.
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║               CARA O CRUZ            ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija [C]ara o [X]ruz: ");
			String eleccion = entrada.next().trim().toUpperCase();
			
			if (!eleccion.equals("C") && !eleccion.equals("X")) { // Verifica validez.
				System.out.println("Debe elegir C o X.");
				continue; // Reinicia la ronda.
			}
			
			boolean moneda = aleatorio.nextBoolean(); // Genera un valor aleatorio true/false.
			String resultado = moneda ? "Cara" : "Cruz"; // Traduce el valor lógico.
			String dibujo = moneda
			? "   _______\n /       \\\n|  CARA  |\n \\\\_______/" // Construye dibujo para cara.
			: "   _______\n /       \\\n|  CRUZ  |\n \\\\_______/"; // Construye dibujo para cruz.
			
			System.out.println(dibujo);
			System.out.println("Resultado del lanzamiento: " + resultado);
			
			if ((eleccion.equals("C") && moneda) || (eleccion.equals("X") && !moneda)) { // Verifica acierto.
				aciertos++;
				System.out.println("¡Adivinó correctamente!");
			} else { // Atiende el caso de error.
				fallos++;
				System.out.println("No acertó esta vez.");
			}
			
			System.out.println("Marcador → Aciertos: " + aciertos + " | Fallos: " + fallos);
			System.out.print("¿Desea continuar? (s/n): "); // Pregunta si sigue jugando.
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // Decide continuidad.
		}
		
		System.out.println("Juego terminado.");
		entrada.close();
	}
}
