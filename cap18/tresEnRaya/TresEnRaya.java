import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class TresEnRaya {
	private static final String RESET = "\u001B[0m"; // Define el código ANSI para reiniciar color.
	private static final String ROJO = "\u001B[31m"; // Define el color rojo para X.
	private static final String AZUL = "\u001B[34m"; // Define el color azul para O.
	private static final Path ARCHIVO_PUNTAJES = Path.of("tres_en_raya_ganadores.txt"); // Define la ruta del archivo de puntajes.
	
	public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		boolean salir = false; // Controla el menú principal.
		
		while (!salir) { // Repite el menú hasta que el usuario decida salir.
			System.out.println("\n╔══════════════════════════════════════╗"); // Dibuja borde superior.
			System.out.println("║             TRES EN RAYA             ║");
			System.out.println("╠══════════════════════════════════════╣"); // Dibuja separador.
			System.out.println("║ 1) Dos jugadores humanos             ║"); // Opción 1.
			System.out.println("║ 2) Un jugador contra la máquina      ║"); // Opción 2.
			System.out.println("║ 3) Ver puntuaciones                  ║"); // Opción 3.
			System.out.println("║ 4) Salir                             ║"); // Opción 4.
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Seleccione una opción: ");
			
			while (!entrada.hasNextInt()) { // Valida que la entrada sea numérica.
				System.out.print("Entrada inválida. Escriba 1, 2, 3 o 4: ");
				entrada.next(); // Descarta token inválido.
			}
			
			int opcion = entrada.nextInt();
			
			switch (opcion) { // Selecciona el comportamiento del menú.
				case 1: jugarHumanoVsHumano(entrada); break; // Ejecuta partida humana.
				case 2: jugarHumanoVsMaquina(entrada); break; // Ejecuta partida contra la máquina.
				case 3: mostrarPuntuaciones(); break;
				case 4: salir = true; break; // Activa la salida del programa.
				default: System.out.println("Opción no válida.");
			}
		}
		
		entrada.close();
	}
	
	public static void jugarHumanoVsHumano(Scanner entrada) throws IOException {
		char[] tablero = crearTablero();
		char turno = 'X'; // Define el símbolo inicial.
		boolean terminado = false; // Marca si la partida terminó.
		
		while (!terminado) { // Repite turnos hasta finalizar.
			imprimirTablero(tablero);
			int posicion = pedirPosicion(entrada, tablero, "Jugador " + turno + ", elija posición (1-9): ");
			tablero[posicion] = turno; // Coloca la ficha en el tablero.
			
			if (hayGanador(tablero, turno)) { // Verifica si el jugador actual ganó.
				imprimirTablero(tablero);
				System.out.println("Gana el jugador " + turno + ".");
				registrarGanador("HUMANO_vs_HUMANO", "Jugador " + turno); // Registra ganador.
				terminado = true;
			} else if (tableroLleno(tablero)) { // Verifica empate.
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_HUMANO", "EMPATE"); // Registra empate.
				terminado = true;
			} else { // Atiende el caso de continuación.
				turno = (turno == 'X') ? 'O' : 'X'; // Cambia el turno.
			}
		}
	}
	
	public static void jugarHumanoVsMaquina(Scanner entrada) throws IOException {
		char[] tablero = crearTablero();
		char jugador = 'X'; // Define símbolo del humano.
		char maquina = 'O'; // Define símbolo de la máquina.
		boolean terminado = false; // Marca si la partida terminó.
		
		while (!terminado) { // Repite rondas de juego.
			imprimirTablero(tablero);
			int posicionHumano = pedirPosicion(entrada, tablero, "Jugador X, elija posición (1-9): ");
			tablero[posicionHumano] = jugador; // Registra jugada humana.
			
			if (hayGanador(tablero, jugador)) { // Verifica victoria humana.
				imprimirTablero(tablero);
				System.out.println("Gana el jugador humano.");
				registrarGanador("HUMANO_vs_MAQUINA", "HUMANO"); // Registra resultado.
				break; // Termina la partida.
			}
			
			if (tableroLleno(tablero)) { // Verifica empate tras jugada humana.
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_MAQUINA", "EMPATE"); // Registra empate.
				break; // Termina la partida.
			}
			
			int posicionMaquina = mejorMovimientoSimple(tablero, maquina, jugador); // Calcula movimiento de la máquina.
			tablero[posicionMaquina] = maquina; // Registra jugada de la máquina.
			System.out.println("La máquina juega en la posición " + (posicionMaquina + 1) + ".");
			
			if (hayGanador(tablero, maquina)) { // Verifica victoria de la máquina.
				imprimirTablero(tablero);
				System.out.println("Gana la computadora.");
				registrarGanador("HUMANO_vs_MAQUINA", "COMPUTADORA"); // Registra resultado.
				terminado = true;
			} else if (tableroLleno(tablero)) { // Verifica empate final.
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_MAQUINA", "EMPATE"); // Registra empate.
				terminado = true;
			}
		}
	}
	
	public static char[] crearTablero() {
		char[] tablero = new char[9]; // Reserva nueve posiciones.
		for (int i = 0; i < tablero.length; i++) { // Recorre todas las posiciones.
			tablero[i] = (char) ('1' + i); // Coloca números visibles del 1 al 9.
		}
		return tablero;
	}
	
	public static void imprimirTablero(char[] t) {
		System.out.println(); // Deja línea en blanco.
		System.out.println(" " + colorear(t[0]) + " | " + colorear(t[1]) + " | " + colorear(t[2]));
		System.out.println("---+---+---");
		System.out.println(" " + colorear(t[3]) + " | " + colorear(t[4]) + " | " + colorear(t[5]));
		System.out.println("---+---+---");
		System.out.println(" " + colorear(t[6]) + " | " + colorear(t[7]) + " | " + colorear(t[8]));
	}
	
	public static String colorear(char simbolo) {
		if (simbolo == 'X') return ROJO + "X" + RESET;
		if (simbolo == 'O') return AZUL + "O" + RESET;
		return String.valueOf(simbolo);
	}
	
	public static int pedirPosicion(Scanner entrada, char[] tablero, String mensaje) {
		while (true) { // Repite hasta que la entrada sea válida.
			System.out.print(mensaje);
			
			while (!entrada.hasNextInt()) { // Verifica que la entrada sea entera.
				System.out.print("Entrada inválida. Ingrese un número del 1 al 9: ");
				entrada.next(); // Descarta el valor inválido.
			}
			
			int pos = entrada.nextInt() - 1; // Convierte a índice interno.
			
			if (pos >= 0 && pos < 9 && tablero[pos] != 'X' && tablero[pos] != 'O') { // Valida rango y disponibilidad.
				return pos;
			}
			
			System.out.println("Posición no disponible.");
		}
	}
	
	public static boolean hayGanador(char[] t, char s) {
		int[][] lineas = { // Define combinaciones ganadoras.
			{0,1,2},{3,4,5},{6,7,8},
			{0,3,6},{1,4,7},{2,5,8},
			{0,4,8},{2,4,6}
		};
		
		for (int[] linea : lineas) { // Recorre cada combinación.
			if (t[linea[0]] == s && t[linea[1]] == s && t[linea[2]] == s) { // Comprueba victoria.
				return true;
			}
		}
		
		return false;
	}
	
	public static boolean tableroLleno(char[] t) {
		for (char c : t) { // Recorre el tablero.
			if (c != 'X' && c != 'O') { // Busca una casilla aún libre.
				return false;
			}
		}
		return true;
	}
	
	public static int mejorMovimientoSimple(char[] tablero, char maquina, char humano) {
		for (int i = 0; i < 9; i++) { // Intenta primero ganar.
			if (tablero[i] != 'X' && tablero[i] != 'O') { // Verifica casilla libre.
				char respaldo = tablero[i]; // Guarda el valor actual.
				tablero[i] = maquina; // Simula jugada de la máquina.
				if (hayGanador(tablero, maquina)) { // Verifica si gana con esa jugada.
					tablero[i] = respaldo; // Restaura tablero.
					return i;
				}
				tablero[i] = respaldo; // Restaura tablero si no gana.
			}
		}
		
		for (int i = 0; i < 9; i++) { // Intenta luego bloquear al humano.
			if (tablero[i] != 'X' && tablero[i] != 'O') { // Verifica casilla libre.
				char respaldo = tablero[i]; // Guarda el valor actual.
				tablero[i] = humano; // Simula jugada del humano.
				if (hayGanador(tablero, humano)) { // Verifica si bloquear allí es necesario.
					tablero[i] = respaldo; // Restaura tablero para que la simulación no altere la partida real.
					return i;
				}
				tablero[i] = respaldo; // Restaura tablero si no hay amenaza.
			}
		}
		
		if (tablero[4] != 'X' && tablero[4] != 'O') return 4; // Toma el centro si está libre.
		
		int[] preferidas = {0, 2, 6, 8, 1, 3, 5, 7}; // Define un orden de preferencia.
		for (int pos : preferidas) { // Recorre posiciones favoritas.
			if (tablero[pos] != 'X' && tablero[pos] != 'O') { // Busca una casilla libre.
				return pos;
			}
		}
		
		return 0;
	}
	
	public static void registrarGanador(String modo, String ganador) throws IOException {
		String linea = modo + " -> " + ganador + System.lineSeparator(); // Construye línea de registro.
		java.nio.file.Files.writeString(ARCHIVO_PUNTAJES, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
	}
	
	public static void mostrarPuntuaciones() throws IOException {
		if (!java.nio.file.Files.exists(ARCHIVO_PUNTAJES)) { // Verifica existencia del archivo.
			System.out.println("No hay puntuaciones registradas todavía.");
			return; // Sale del método.
		}
		
		// readAllLines carga el archivo completo en memoria, lo que basta para un
		// historial corto; un archivo muy grande se leería línea por línea
		List<String> lineas = java.nio.file.Files.readAllLines(ARCHIVO_PUNTAJES);
		System.out.println("\n=== HISTORIAL DE GANADORES ===");
		for (String linea : lineas) { // Recorre cada línea.
			System.out.println(linea);
		}
	}
}
