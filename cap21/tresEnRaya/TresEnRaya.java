import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class TresEnRaya {
	private static final String RESET = "\u001B[0m"; // sin este código, el color seguiría en todo el texto
	private static final String ROJO = "\u001B[31m"; // código ANSI que interpreta la consola
	private static final String AZUL = "\u001B[34m";
	private static final Path ARCHIVO_PUNTAJES = Path.of("tres_en_raya_ganadores.txt"); // ruta relativa a la carpeta de ejecución
	
	public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		boolean salir = false;
		
		while (!salir) { // cada partida regresa a este menú
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║             TRES EN RAYA             ║");
			System.out.println("╠══════════════════════════════════════╣");
			System.out.println("║ 1) Dos jugadores humanos             ║");
			System.out.println("║ 2) Un jugador contra la máquina      ║");
			System.out.println("║ 3) Ver puntuaciones                  ║");
			System.out.println("║ 4) Salir                             ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Seleccione una opción: ");
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Escriba 1, 2, 3 o 4: ");
				entrada.next(); // sin esta línea el ciclo no terminaría nunca
			}
			
			int opcion = entrada.nextInt();
			
			switch (opcion) { // cada opción delega en un método
				case 1: jugarHumanoVsHumano(entrada); break;
				case 2: jugarHumanoVsMaquina(entrada); break;
				case 3: mostrarPuntuaciones(); break;
				case 4: salir = true; break; // termina el while
				default: System.out.println("Opción no válida.");
			}
		}
		
		entrada.close();
	}
	
	public static void jugarHumanoVsHumano(Scanner entrada) throws IOException {
		char[] tablero = crearTablero();
		char turno = 'X'; // X siempre abre la partida
		boolean terminado = false;
		
		while (!terminado) { // como máximo, nueve turnos
			imprimirTablero(tablero);
			int posicion = pedirPosicion(entrada, tablero, "Jugador " + turno + ", elija posición (1-9): ");
			tablero[posicion] = turno; // pedirPosicion garantiza que está libre
			
			if (hayGanador(tablero, turno)) { // solo puede ganar quien acaba de mover
				imprimirTablero(tablero);
				System.out.println("Gana el jugador " + turno + ".");
				registrarGanador("HUMANO_vs_HUMANO", "Jugador " + turno);
				terminado = true;
			} else if (tableroLleno(tablero)) { // se comprueba después: la última ficha puede ganar
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_HUMANO", "EMPATE");
				terminado = true;
			} else {
				turno = (turno == 'X') ? 'O' : 'X';
			}
		}
	}
	
	// Cada vuelta resuelve dos jugadas y comprueba el resultado tras
	// cada una: la partida puede terminar antes de que juegue la máquina.
	public static void jugarHumanoVsMaquina(Scanner entrada) throws IOException {
		char[] tablero = crearTablero();
		char jugador = 'X';
		char maquina = 'O';
		boolean terminado = false;
		
		while (!terminado) { // cada vuelta incluye las dos jugadas
			imprimirTablero(tablero);
			int posicionHumano = pedirPosicion(entrada, tablero, "Jugador X, elija posición (1-9): ");
			tablero[posicionHumano] = jugador;
			
			if (hayGanador(tablero, jugador)) { // antes de que responda la máquina
				imprimirTablero(tablero);
				System.out.println("Gana el jugador humano.");
				registrarGanador("HUMANO_vs_MAQUINA", "HUMANO");
				break; // la máquina ya no debe jugar
			}
			
			if (tableroLleno(tablero)) { // el humano ocupa la novena casilla
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_MAQUINA", "EMPATE");
				break; // la máquina ya no debe jugar
			}
			
			int posicionMaquina = mejorMovimientoSimple(tablero, maquina, jugador); // gana, bloquea o elige una casilla
			tablero[posicionMaquina] = maquina;
			System.out.println("La máquina juega en la posición " + (posicionMaquina + 1) + ".");
			
			if (hayGanador(tablero, maquina)) {
				imprimirTablero(tablero);
				System.out.println("Gana la computadora.");
				registrarGanador("HUMANO_vs_MAQUINA", "COMPUTADORA");
				terminado = true;
			} else if (tableroLleno(tablero)) {
				imprimirTablero(tablero);
				System.out.println("La partida termina en empate.");
				registrarGanador("HUMANO_vs_MAQUINA", "EMPATE");
				terminado = true;
			}
		}
	}
	
	// Las casillas libres guardan su número: el tablero impreso indica
	// qué escribir y no hace falta otro arreglo para las ocupadas.
	public static char[] crearTablero() {
		char[] tablero = new char[9]; // un arreglo basta: fila = i / 3, columna = i % 3
		for (int i = 0; i < tablero.length; i++) {
			tablero[i] = (char) ('1' + i); // el dígito indica qué escribir para elegirla
		}
		return tablero;
	}
	
	public static void imprimirTablero(char[] t) {
		System.out.println();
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
		while (true) { // solo se sale con return
			System.out.print(mensaje);
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Ingrese un número del 1 al 9: ");
				entrada.next(); // sin esta línea el ciclo se repetiría sin fin
			}
			
			int pos = entrada.nextInt() - 1; // el usuario cuenta desde 1; el arreglo, desde 0
			
			if (pos >= 0 && pos < 9 && tablero[pos] != 'X' && tablero[pos] != 'O') { // el rango va primero: protege el acceso a tablero[pos]
				return pos;
			}
			
			System.out.println("Posición no disponible.");
		}
	}
	
	// Las ocho líneas se declaran como datos; así se evitan ocho
	// condiciones escritas a mano, más difíciles de revisar.
	public static boolean hayGanador(char[] t, char s) {
		int[][] lineas = { // tres filas, tres columnas y dos diagonales
			{0,1,2},{3,4,5},{6,7,8},
			{0,3,6},{1,4,7},{2,5,8},
			{0,4,8},{2,4,6}
		};
		
		for (int[] linea : lineas) {
			if (t[linea[0]] == s && t[linea[1]] == s && t[linea[2]] == s) {
				return true;
			}
		}
		
		return false;
	}
	
	// Termina en cuanto encuentra una casilla libre.
	public static boolean tableroLleno(char[] t) {
		for (char c : t) {
			if (c != 'X' && c != 'O') { // basta una libre para que no haya empate
				return false;
			}
		}
		return true;
	}
	
	// Prioridades: ganar, bloquear, centro, esquinas y lados. No analiza
	// jugadas futuras, y por eso un jugador atento puede vencerla.
	public static int mejorMovimientoSimple(char[] tablero, char maquina, char humano) {
		for (int i = 0; i < 9; i++) { // prioridad 1: ganar en esta jugada
			if (tablero[i] != 'X' && tablero[i] != 'O') {
				char respaldo = tablero[i]; // la simulación usa el tablero real
				tablero[i] = maquina; // prueba la jugada sin anunciarla
				if (hayGanador(tablero, maquina)) {
					tablero[i] = respaldo; // se deshace antes de devolver la posición
					return i;
				}
				tablero[i] = respaldo; // deja el tablero como estaba
			}
		}
		
		for (int i = 0; i < 9; i++) { // prioridad 2: impedir que gane el humano
			if (tablero[i] != 'X' && tablero[i] != 'O') {
				char respaldo = tablero[i]; // la simulación usa el tablero real
				tablero[i] = humano; // ¿ganaría si ocupara esta casilla?
				if (hayGanador(tablero, humano)) {
					tablero[i] = respaldo; // Restaura tablero para que la simulación no altere la partida real.
					return i;
				}
				tablero[i] = respaldo; // deja el tablero como estaba
			}
		}
		
		if (tablero[4] != 'X' && tablero[4] != 'O') return 4; // prioridad 3: el centro participa en cuatro líneas
		
		int[] preferidas = {0, 2, 6, 8, 1, 3, 5, 7}; // esquinas (tres líneas) antes que lados (dos)
		for (int pos : preferidas) {
			if (tablero[pos] != 'X' && tablero[pos] != 'O') {
				return pos;
			}
		}
		
		return 0;
	}
	
	// CREATE crea el archivo la primera vez; APPEND agrega al final.
	public static void registrarGanador(String modo, String ganador) throws IOException {
		String linea = modo + " -> " + ganador + System.lineSeparator();
		java.nio.file.Files.writeString(ARCHIVO_PUNTAJES, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
	}
	
	// Sin archivo no hay error: nadie ha terminado una partida.
	public static void mostrarPuntuaciones() throws IOException {
		if (!java.nio.file.Files.exists(ARCHIVO_PUNTAJES)) {
			System.out.println("No hay puntuaciones registradas todavía.");
			return; // evita leer un archivo inexistente
		}
		
		// readAllLines carga el archivo completo en memoria, lo que basta para un
		// historial corto; un archivo muy grande se leería línea por línea
		List<String> lineas = java.nio.file.Files.readAllLines(ARCHIVO_PUNTAJES);
		System.out.println("\n=== HISTORIAL DE GANADORES ===");
		// cada línea guardada tiene la forma «modo -> ganador»
		for (String linea : lineas) {
			System.out.println(linea);
		}
	}
}
