import java.util.Random;
import java.util.Scanner;

public class ParOImpar {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean seguir = true; // empieza en true para jugar al menos una ronda
		int puntosJugador = 0; // fuera del while: se conserva entre rondas
		int puntosComputadora = 0;
		
		while (seguir) { // cada vuelta es una ronda
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║              PAR O IMPAR             ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija [P]ar o [I]mpar: ");
			String eleccion = entrada.next().trim().toUpperCase();
			if (!eleccion.equals("P") && !eleccion.equals("I")) { // ya está en mayúsculas
				System.out.println("Debe escribir P o I.");
				continue; // la ronda no válida no altera el marcador
			}
			
			System.out.print("Ingrese un número entre 0 y 5: ");
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Ingrese un entero entre 0 y 5: ");
				entrada.next(); // sin esta línea el ciclo se repetiría sin fin
			}
			
			int numeroJugador = entrada.nextInt();
			if (numeroJugador < 0 || numeroJugador > 5) { // cinco dedos: el número va de 0 a 5
				System.out.println("El número debe estar entre 0 y 5.");
				continue; // también se pide de nuevo la elección
			}
			
			// nextInt(6) devuelve un entero entre 0 y 5, ambos incluidos.
			int numeroComputadora = aleatorio.nextInt(6);
			int suma = numeroJugador + numeroComputadora;
			boolean esPar = suma % 2 == 0; // residuo 0 al dividir entre 2
			
			System.out.println("┌──────────────────────────────────────┐");
			System.out.println("│ Tu número        : " + String.format("%-16s", numeroJugador) + "│");
			System.out.println("│ Número máquina   : " + String.format("%-16s", numeroComputadora) + "│");
			System.out.println("│ Suma total       : " + String.format("%-16s", suma) + "│");
			System.out.println("│ Resultado        : " + String.format("%-16s", esPar ? "PAR" : "IMPAR") + "│");
			System.out.println("└──────────────────────────────────────┘");
			
			if ((eleccion.equals("P") && esPar) || (eleccion.equals("I") && !esPar)) { // acertó
				puntosJugador++;
				System.out.println("Gana el jugador.");
			} else { // sin empate ni victoria, gana la máquina
				puntosComputadora++;
				System.out.println("Gana la computadora.");
			}
			System.out.println("Marcador → Jugador: " + puntosJugador + " | Computadora: " + puntosComputadora);
			System.out.print("¿Desea seguir? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			seguir = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		System.out.println("Fin de la partida.");
		entrada.close();
	}
}
