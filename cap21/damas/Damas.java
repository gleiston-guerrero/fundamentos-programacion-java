import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Damas {
	private static final String RESET = "\u001B[0m"; // sin este código, el color seguiría en todo el texto
	private static final String ROJO = "\u001B[31m"; // código ANSI que interpreta la consola
	private static final String AZUL = "\u001B[34m";
	private static final Path ARCHIVO_PUNTAJES = Path.of("damas_ganadores.txt"); // ruta relativa a la carpeta de ejecución
	
	public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		boolean salir = false;
		while (!salir) { // cada partida regresa a este menú
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║                 DAMAS                ║");
			System.out.println("╠══════════════════════════════════════╣");
			System.out.println("║ 1) Dos jugadores humanos             ║");
			System.out.println("║ 2) Un jugador contra la máquina      ║");
			System.out.println("║ 3) Ver puntuaciones                  ║");
			System.out.println("║ 4) Salir                             ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Seleccione una opción: ");
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Ingrese 1, 2, 3 o 4: ");
				entrada.next(); // sin esta línea el ciclo no terminaría nunca
			}
			
			int opcion = entrada.nextInt();
			switch (opcion) { // cada opción delega en un método
				case 1: jugarHumanoVsHumano(entrada); break;
				case 2: jugarHumanoVsMaquina(entrada); break;
				case 3: mostrarPuntuaciones(); break;
				case 4: salir = true; break; // el while termina en la siguiente comprobación
				default: System.out.println("Opción no válida.");
			}
		}
		
		entrada.close();
	}
	
	// Pierde quien, en su turno, no tiene movimientos.
	public static void jugarHumanoVsHumano(Scanner entrada) throws IOException {
		char[][] tablero = crearTablero();
		char turno = 'A';
		
		while (true) { // termina con break cuando alguien no puede mover
			imprimirTablero(tablero);
			if (!existenMovimientos(tablero, turno)) { // sin movimientos, pierde quien tiene el turno
				char ganador = (turno == 'A') ? 'B' : 'A';
				System.out.println("Gana el jugador " + ganador + ".");
				registrarGanador("HUMANO_vs_HUMANO", "Jugador " + ganador);
				break;
			}
			
			System.out.println("Turno del jugador " + turno + ".");
			moverHumano(entrada, tablero, turno);
			turno = (turno == 'A') ? 'B' : 'A';
		}
	}
	
	public static void jugarHumanoVsMaquina(Scanner entrada) throws IOException {
		char[][] tablero = crearTablero();
		char humano = 'A';
		char maquina = 'B';
		char turno = 'A'; // abre la partida el humano
		
		while (true) { // termina con break cuando alguien no puede mover
			imprimirTablero(tablero);
			
			if (!existenMovimientos(tablero, turno)) { // sin movimientos, pierde quien tiene el turno
				char ganador = (turno == humano) ? maquina : humano; // gana quien no tiene el turno
				
				if (ganador == humano) {
					System.out.println("Gana el jugador humano.");
					registrarGanador("HUMANO_vs_MAQUINA", "HUMANO");
				} else {
					System.out.println("Gana la computadora.");
					registrarGanador("HUMANO_vs_MAQUINA", "COMPUTADORA");
				}
				break;
			}
			if (turno == humano) {
				System.out.println("Turno del jugador A.");
				moverHumano(entrada, tablero, humano);
			} else {
				System.out.println("Turno de la computadora.");
				moverMaquina(tablero, maquina);
			}
			
			turno = (turno == 'A') ? 'B' : 'A';
		}
	}
	
	// Se juega en las casillas oscuras: fila más columna impar.
	public static char[][] crearTablero() {
		char[][] t = new char[8][8];
		
		for (int f = 0; f < 8; f++) {
			for (int c = 0; c < 8; c++) {
				t[f][c] = '.';
			}
		}
		
		for (int f = 0; f < 3; f++) { // B ocupa las tres filas superiores
			for (int c = 0; c < 8; c++) {
				if ((f + c) % 2 == 1) t[f][c] = 'B'; // suma impar: casilla oscura
			}
		}
		
		for (int f = 5; f < 8; f++) { // A ocupa las tres filas inferiores
			for (int c = 0; c < 8; c++) {
				if ((f + c) % 2 == 1) t[f][c] = 'A';
			}
		}
		return t;
	}
	
	// Los números que se muestran son los que se escriben al jugar.
	public static void imprimirTablero(char[][] t) {
		System.out.println("\n    1 2 3 4 5 6 7 8");
		for (int f = 0; f < 8; f++) {
			System.out.print(" " + (f + 1) + "  ");
			for (int c = 0; c < 8; c++) {
				char pieza = t[f][c];
				String texto = "."; // valor de una casilla vacía
				if (pieza == 'A') texto = ROJO + "A" + RESET;
				if (pieza == 'B') texto = AZUL + "B" + RESET;
				System.out.print(texto + " ");
			}
			System.out.println();
		}
	}
	
	// Un movimiento no válido no consume el turno: se vuelve a pedir.
	public static void moverHumano(Scanner entrada, char[][] t, char jugador) {
		while (true) { // solo se sale con break
			System.out.print("Ingrese filaOrigen columnaOrigen filaDestino columnaDestino: ");
			
			while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
				System.out.print("Entrada inválida. Ingrese cuatro enteros: ");
				entrada.next(); // Descarta token inválido para que el escáner no repita el mismo error.
			}
			
			int fo = entrada.nextInt() - 1;
			int co = entrada.nextInt() - 1;
			int fd = entrada.nextInt() - 1;
			int cd = entrada.nextInt() - 1;
			if (movimientoValido(t, jugador, fo, co, fd, cd)) { // las reglas están en un único método
				aplicarMovimiento(t, fo, co, fd, cd);
				break;
			}
			System.out.println("Movimiento inválido.");
		}
	}
	
	public static void moverMaquina(char[][] t, char jugador) {
		List<int[]> movimientos = obtenerMovimientos(t, jugador); // no está vacía: se comprobó antes del turno
		int[] m = movimientos.get(0); // estrategia mínima: el primero de la lista
		aplicarMovimiento(t, m[0], m[1], m[2], m[3]); // m guarda fila y columna de origen y destino
		System.out.println("La computadora mueve de (" + (m[0] + 1) + "," + (m[1] + 1) + ") a (" + (m[2] + 1) + "," + (m[3] + 1) + ").");
	}
	
	// Reglas de esta versión: avance en diagonal y captura simple.
	// No incluye coronación ni capturas encadenadas.
	public static boolean movimientoValido(char[][] t, char jugador, int fo, int co, int fd, int cd) {
		if (fo < 0 || fo >= 8 || co < 0 || co >= 8 || fd < 0 || fd >= 8 || cd < 0 || cd >= 8) return false; // primero, para no salir del arreglo
		if (t[fo][co] != jugador) return false; // solo se mueven piezas propias
		if (t[fd][cd] != '.') return false;
		
		int direccion = (jugador == 'A') ? -1 : 1; // A avanza hacia la fila 0; B, hacia la 7
		int df = fd - fo; // positivo si baja
		int dc = cd - co;
		
		if (df == direccion && Math.abs(dc) == 1) return true; // una fila y una columna: movimiento simple
		
		if (df == 2 * direccion && Math.abs(dc) == 2) { // dos filas y dos columnas: posible captura
			int fm = (fo + fd) / 2; // punto medio entre origen y destino
			int cm = (co + cd) / 2;
			// Solo se captura saltando sobre una pieza del rival.
			char rival = (jugador == 'A') ? 'B' : 'A';
			return t[fm][cm] == rival;
		}
		return false;
	}
	
	// Supone que el movimiento ya fue validado.
	public static void aplicarMovimiento(char[][] t, int fo, int co, int fd, int cd) {
		char pieza = t[fo][co]; // se guarda antes de vaciar la casilla
		t[fo][co] = '.';
		t[fd][cd] = pieza;
		
		if (Math.abs(fd - fo) == 2) { // solo una captura avanza dos filas
			int fm = (fo + fd) / 2;
			int cm = (co + cd) / 2;
			t[fm][cm] = '.';
		}
	}
	
	// Reutiliza la lista de movimientos: no repite los ciclos.
	public static boolean existenMovimientos(char[][] t, char jugador) {
		return !obtenerMovimientos(t, jugador).isEmpty();
	}
	// Prueba cada pieza propia contra las 64 casillas: no es lo más
	// rápido, pero así la regla se escribe una sola vez.
	public static List<int[]> obtenerMovimientos(char[][] t, char jugador) {
		List<int[]> movimientos = new ArrayList<>();
		
		for (int fo = 0; fo < 8; fo++) {
			for (int co = 0; co < 8; co++) {
				if (t[fo][co] == jugador) { // evita probar 64 destinos desde casillas ajenas
					for (int fd = 0; fd < 8; fd++) {
						for (int cd = 0; cd < 8; cd++) {
							if (movimientoValido(t, jugador, fo, co, fd, cd)) { // la misma regla que se aplica al humano
								movimientos.add(new int[]{fo, co, fd, cd});
							}
						}
					}
				}
			}
		}
		
		return movimientos;
	}
	// Modo de anexión: conserva los resultados anteriores.
	public static void registrarGanador(String modo, String ganador) throws IOException {
		String linea = modo + " -> " + ganador + System.lineSeparator(); // lineSeparator se adapta al sistema operativo
		Files.writeString(ARCHIVO_PUNTAJES, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
	}
	
	public static void mostrarPuntuaciones() throws IOException {
		if (!Files.exists(ARCHIVO_PUNTAJES)) { // no existe hasta terminar la primera partida
			System.out.println("No hay puntuaciones registradas todavía.");
			return;
		}
		
		List<String> lineas = Files.readAllLines(ARCHIVO_PUNTAJES);
		System.out.println("\n=== HISTORIAL DE GANADORES ===");
		for (String linea : lineas) {
			System.out.println(linea);
		}
	}
}
