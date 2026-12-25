import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijera {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // Controla si el usuario desea seguir jugando.
		int victoriasJugador = 0; // Cuenta victorias del jugador.
		int victoriasMaquina = 0; // Cuenta victorias de la máquina.
		int empates = 0; // Cuenta empates.
		
		while (continuar) { // Mantiene el juego activo.
			// Menú dibujado con caracteres de caja
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║         PIEDRA · PAPEL · TIJERA      ║");
			System.out.println("╠══════════════════════════════════════╣");
			System.out.println("║ 1) Piedra                            ║");
			System.out.println("║ 2) Papel                             ║");
			System.out.println("║ 3) Tijera                            ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija una opción: ");
			
			while (!entrada.hasNextInt()) { // Verifica que la entrada sea numérica.
				System.out.print("Entrada inválida. Escriba 1, 2 o 3: ");
				entrada.next(); // Descarta el valor inválido.
			}
			
			int jugadaJugador = entrada.nextInt();
			
			if (jugadaJugador < 1 || jugadaJugador > 3) { // Comprueba rango permitido.
				System.out.println("La opción debe estar entre 1 y 3.");
				continue; // Vuelve al inicio del ciclo.
			}
			
			int jugadaMaquina = aleatorio.nextInt(3) + 1; // Genera la jugada de la máquina.
			String nombreJugador = nombreJugada(jugadaJugador); // Traduce jugada del jugador.
			String nombreMaquina = nombreJugada(jugadaMaquina); // Traduce jugada de la máquina.
			
			// Marco con las jugadas de la ronda
			System.out.println("┌──────────────────────────────────────┐");
			System.out.println("│ Tú eliges      : " + ajustar(nombreJugador) + " │");
			System.out.println("│ Computadora    : " + ajustar(nombreMaquina) + " │");
			System.out.println("└──────────────────────────────────────┘");
			
			if (jugadaJugador == jugadaMaquina) { // Atiende empate.
				empates++;
				System.out.println("Resultado: empate.");
			} else if ((jugadaJugador == 1 && jugadaMaquina == 3) || // Evalúa victoria con piedra.
			(jugadaJugador == 2 && jugadaMaquina == 1) || // Evalúa victoria con papel.
			(jugadaJugador == 3 && jugadaMaquina == 2)) { // Evalúa victoria con tijera.
				victoriasJugador++;
				System.out.println("Resultado: gana el jugador.");
			} else { // Atiende el caso restante.
				victoriasMaquina++;
				System.out.println("Resultado: gana la computadora.");
			}
			
			System.out.println("Marcador → Jugador: " + victoriasJugador + " | Máquina: " + victoriasMaquina + " | Empates: " + empates);
			System.out.print("¿Desea otra ronda? (s/n): "); // Consulta continuidad.
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // Decide si continúa.
		}
		
		System.out.println("Juego finalizado.");
		entrada.close();
	}
	
	public static String nombreJugada(int opcion) {
		switch (opcion) { // Selecciona el nombre según el valor.
			case 1: return "Piedra";
			case 2: return "Papel";
			default: return "Tijera";
		}
	}
	
	public static String ajustar(String texto) {
		return String.format("%-12s", texto);
	}
}
