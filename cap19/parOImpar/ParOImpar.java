import java.util.Random;
import java.util.Scanner;

public class ParOImpar {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean seguir = true; // Controla si el jugador continúa.
		int puntosJugador = 0; // Guarda la puntuación del jugador.
		int puntosComputadora = 0; // Guarda la puntuación de la computadora.
		
		while (seguir) { // Repite rondas del juego.
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║              PAR O IMPAR             ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija [P]ar o [I]mpar: ");
			String eleccion = entrada.next().trim().toUpperCase();
			if (!eleccion.equals("P") && !eleccion.equals("I")) { // Valida la elección.
				System.out.println("Debe escribir P o I.");
				continue; // Vuelve a pedir la entrada.
			}
			
			System.out.print("Ingrese un número entre 0 y 5: ");
			
			while (!entrada.hasNextInt()) { // Verifica que sea entero.
				System.out.print("Entrada inválida. Ingrese un entero entre 0 y 5: ");
				entrada.next(); // Descarta el valor inválido.
			}
			
			int numeroJugador = entrada.nextInt();
			if (numeroJugador < 0 || numeroJugador > 5) { // Verifica el rango permitido.
				System.out.println("El número debe estar entre 0 y 5.");
				continue; // Vuelve a comenzar la ronda.
			}
			
			// nextInt(6) devuelve un entero entre 0 y 5, ambos incluidos.
			int numeroComputadora = aleatorio.nextInt(6); // Genera número de la computadora.
			int suma = numeroJugador + numeroComputadora; // Calcula la suma de ambos números.
			boolean esPar = suma % 2 == 0; // Determina si la suma es par.
			
			System.out.println("┌──────────────────────────────────────┐");
			System.out.println("│ Tu número        : " + String.format("%-16s", numeroJugador) + "│");
			System.out.println("│ Número máquina   : " + String.format("%-16s", numeroComputadora) + "│");
			System.out.println("│ Suma total       : " + String.format("%-16s", suma) + "│");
			System.out.println("│ Resultado        : " + String.format("%-16s", esPar ? "PAR" : "IMPAR") + "│");
			System.out.println("└──────────────────────────────────────┘");
			
			if ((eleccion.equals("P") && esPar) || (eleccion.equals("I") && !esPar)) { // Evalúa si gana el jugador.
				puntosJugador++;
				System.out.println("Gana el jugador.");
			} else { // Atiende el caso restante.
				puntosComputadora++;
				System.out.println("Gana la computadora.");
			}
			System.out.println("Marcador → Jugador: " + puntosJugador + " | Computadora: " + puntosComputadora);
			System.out.print("¿Desea seguir? (s/n): "); // Pregunta si continúa.
			String respuesta = entrada.next().trim().toLowerCase();
			seguir = respuesta.equals("s"); // Decide continuidad.
		}
		
		System.out.println("Fin de la partida.");
		entrada.close();
	}
}
