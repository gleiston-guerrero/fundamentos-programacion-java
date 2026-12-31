import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijera {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // empieza en true para jugar al menos una ronda
		int victoriasJugador = 0; // fuera del while: el marcador se conserva
		int victoriasMaquina = 0;
		int empates = 0;
		
		while (continuar) { // cada vuelta es una ronda
			// Menú dibujado con caracteres de caja
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║         PIEDRA · PAPEL · TIJERA      ║");
			System.out.println("╠══════════════════════════════════════╣");
			System.out.println("║ 1) Piedra                            ║");
			System.out.println("║ 2) Papel                             ║");
			System.out.println("║ 3) Tijera                            ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija una opción: ");
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Escriba 1, 2 o 3: ");
				entrada.next(); // sin esta línea el ciclo se repetiría sin fin
			}
			
			int jugadaJugador = entrada.nextInt();
			
			if (jugadaJugador < 1 || jugadaJugador > 3) { // es un entero, pero puede no ser una opción
				System.out.println("La opción debe estar entre 1 y 3.");
				continue; // la ronda no válida no altera el marcador
			}
			
			int jugadaMaquina = aleatorio.nextInt(3) + 1; // de 1 a 3, como las opciones del menú
			String nombreJugador = nombreJugada(jugadaJugador); // un método evita repetir el switch
			String nombreMaquina = nombreJugada(jugadaMaquina);
			
			// Marco con las jugadas de la ronda
			System.out.println("┌──────────────────────────────────────┐");
			System.out.println("│ Tú eliges      : " + ajustar(nombreJugador) + " │");
			System.out.println("│ Computadora    : " + ajustar(nombreMaquina) + " │");
			System.out.println("└──────────────────────────────────────┘");
			
			if (jugadaJugador == jugadaMaquina) { // primero el empate: simplifica las demás condiciones
				empates++;
				System.out.println("Resultado: empate.");
			} else if ((jugadaJugador == 1 && jugadaMaquina == 3) || // piedra vence a tijera
			(jugadaJugador == 2 && jugadaMaquina == 1) || // papel vence a piedra
			(jugadaJugador == 3 && jugadaMaquina == 2)) { // tijera vence a papel
				victoriasJugador++;
				System.out.println("Resultado: gana el jugador.");
			} else { // sin empate ni victoria, gana la máquina
				victoriasMaquina++;
				System.out.println("Resultado: gana la computadora.");
			}
			
			System.out.println("Marcador → Jugador: " + victoriasJugador + " | Máquina: " + victoriasMaquina + " | Empates: " + empates);
			System.out.print("¿Desea otra ronda? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		System.out.println("Juego finalizado.");
		entrada.close();
	}
	
	public static String nombreJugada(int opcion) {
		switch (opcion) { // cada case devuelve, por eso no hace falta break
			case 1: return "Piedra";
			case 2: return "Papel";
			default: return "Tijera";
		}
	}
	
	public static String ajustar(String texto) {
		return String.format("%-12s", texto);
	}
}
