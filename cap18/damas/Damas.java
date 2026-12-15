import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Damas {
	private static final String RESET = "\u001B[0m"; // Define código de reinicio ANSI.
	private static final String ROJO = "\u001B[31m"; // Define color rojo para piezas A.
	private static final String AZUL = "\u001B[34m"; // Define color azul para piezas B.
	private static final Path ARCHIVO_PUNTAJES = Path.of("damas_ganadores.txt"); // Define archivo de puntajes.
	
	public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		boolean salir = false; // Controla menú principal.
		while (!salir) { // Mantiene el menú activo.
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║                 DAMAS                ║");
			System.out.println("╠══════════════════════════════════════╣");
			System.out.println("║ 1) Dos jugadores humanos             ║"); // Opción 1.
			System.out.println("║ 2) Un jugador contra la máquina      ║"); // Opción 2.
			System.out.println("║ 3) Ver puntuaciones                  ║"); // Opción 3.
			System.out.println("║ 4) Salir                             ║"); // Opción 4.
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Seleccione una opción: ");
			
			while (!entrada.hasNextInt()) { // Verifica entrada entera.
				System.out.print("Entrada inválida. Ingrese 1, 2, 3 o 4: ");
				entrada.next(); // Descarta dato inválido.
			}
			
			int opcion = entrada.nextInt();
			switch (opcion) { // Selecciona acción del menú.
				case 1: jugarHumanoVsHumano(entrada); break; // Ejecuta modo humano.
				case 2: jugarHumanoVsMaquina(entrada); break; // Ejecuta modo máquina.
				case 3: mostrarPuntuaciones(); break;
				case 4: salir = true; break; // Sale del programa.
				default: System.out.println("Opción no válida.");
			}
		}
		
		entrada.close();
	}
	
	public static void jugarHumanoVsHumano(Scanner entrada) throws IOException {
		char[][] tablero = crearTablero(); // Construye tablero inicial.
		char turno = 'A'; // Define turno inicial.
		
		while (true) { // Repite hasta terminar.
			imprimirTablero(tablero);
			if (!existenMovimientos(tablero, turno)) { // Verifica si el jugador actual puede moverse.
				char ganador = (turno == 'A') ? 'B' : 'A'; // Determina ganador contrario.
				System.out.println("Gana el jugador " + ganador + ".");
				registrarGanador("HUMANO_vs_HUMANO", "Jugador " + ganador); // Registra resultado.
				break;
			}
			
			System.out.println("Turno del jugador " + turno + ".");
			moverHumano(entrada, tablero, turno); // Ejecuta movimiento humano.
			turno = (turno == 'A') ? 'B' : 'A'; // Cambia de turno.
		}
	}
	
	public static void jugarHumanoVsMaquina(Scanner entrada) throws IOException {
		char[][] tablero = crearTablero(); // Construye tablero inicial.
		char humano = 'A'; // Define símbolo humano.
		char maquina = 'B'; // Define símbolo máquina.
		char turno = 'A'; // Establece turno inicial.
		
		while (true) { // Repite hasta terminar.
			imprimirTablero(tablero);
			
			if (!existenMovimientos(tablero, turno)) { // Verifica si el jugador actual puede moverse.
				char ganador = (turno == humano) ? maquina : humano; // Determina ganador.
				
				if (ganador == humano) { // Evalúa si ganó el humano.
					System.out.println("Gana el jugador humano.");
					registrarGanador("HUMANO_vs_MAQUINA", "HUMANO"); // Registra resultado.
				} else { // Atiende victoria de la máquina.
					System.out.println("Gana la computadora.");
					registrarGanador("HUMANO_vs_MAQUINA", "COMPUTADORA"); // Registra resultado.
				}
				break;
			}
			if (turno == humano) { // Atiende turno del humano.
				System.out.println("Turno del jugador A.");
				moverHumano(entrada, tablero, humano); // Ejecuta movimiento humano.
			} else { // Atiende turno de la máquina.
				System.out.println("Turno de la computadora.");
				moverMaquina(tablero, maquina); // Ejecuta movimiento automático.
			}
			
			turno = (turno == 'A') ? 'B' : 'A'; // Alterna el turno.
		}
	}
	
	public static char[][] crearTablero() {
		char[][] t = new char[8][8];
		
		for (int f = 0; f < 8; f++) { // Recorre filas.
			for (int c = 0; c < 8; c++) { // Recorre columnas.
				t[f][c] = '.';
			}
		}
		
		for (int f = 0; f < 3; f++) { // Recorre filas iniciales de B.
			for (int c = 0; c < 8; c++) { // Recorre columnas.
				if ((f + c) % 2 == 1) t[f][c] = 'B'; // Coloca piezas B en casillas oscuras.
			}
		}
		
		for (int f = 5; f < 8; f++) { // Recorre filas iniciales de A.
			for (int c = 0; c < 8; c++) { // Recorre columnas.
				if ((f + c) % 2 == 1) t[f][c] = 'A'; // Coloca piezas A en casillas oscuras.
			}
		}
		return t;
	}
	
	public static void imprimirTablero(char[][] t) {
		System.out.println("\n    1 2 3 4 5 6 7 8");
		for (int f = 0; f < 8; f++) { // Recorre filas.
			System.out.print(" " + (f + 1) + "  ");
			for (int c = 0; c < 8; c++) { // Recorre columnas.
				char pieza = t[f][c]; // Obtiene el contenido de la casilla.
				String texto = "."; // Prepara representación por defecto.
				if (pieza == 'A') texto = ROJO + "A" + RESET; // Colorea pieza A.
				if (pieza == 'B') texto = AZUL + "B" + RESET; // Colorea pieza B.
				System.out.print(texto + " ");
			}
			System.out.println(); // Salta de línea al final de la fila.
		}
	}
	
	public static void moverHumano(Scanner entrada, char[][] t, char jugador) {
		while (true) { // Repite hasta lograr un movimiento válido.
			System.out.print("Ingrese filaOrigen columnaOrigen filaDestino columnaDestino: ");
			
			while (!entrada.hasNextInt()) { // Verifica que se ingresen enteros.
				System.out.print("Entrada inválida. Ingrese cuatro enteros: ");
				entrada.next(); // Descarta token inválido para que el escáner no repita el mismo error.
			}
			
			int fo = entrada.nextInt() - 1;
			int co = entrada.nextInt() - 1;
			int fd = entrada.nextInt() - 1;
			int cd = entrada.nextInt() - 1;
			if (movimientoValido(t, jugador, fo, co, fd, cd)) { // Verifica si el movimiento es válido.
				aplicarMovimiento(t, fo, co, fd, cd); // Ejecuta el movimiento.
				break; // Sale del bucle.
			}
			System.out.println("Movimiento inválido.");
		}
	}
	
	public static void moverMaquina(char[][] t, char jugador) {
		List<int[]> movimientos = obtenerMovimientos(t, jugador); // Reúne movimientos disponibles.
		int[] m = movimientos.get(0); // Toma el primero disponible como estrategia simple.
		aplicarMovimiento(t, m[0], m[1], m[2], m[3]); // Aplica el movimiento elegido.
		System.out.println("La computadora mueve de (" + (m[0] + 1) + "," + (m[1] + 1) + ") a (" + (m[2] + 1) + "," + (m[3] + 1) + ").");
	}
	
	public static boolean movimientoValido(char[][] t, char jugador, int fo, int co, int fd, int cd) {
		if (fo < 0 || fo >= 8 || co < 0 || co >= 8 || fd < 0 || fd >= 8 || cd < 0 || cd >= 8) return false; // Verifica rangos.
		if (t[fo][co] != jugador) return false; // Verifica que la pieza de origen pertenezca al jugador.
		if (t[fd][cd] != '.') return false; // Verifica que la casilla destino esté vacía.
		
		int direccion = (jugador == 'A') ? -1 : 1; // Define la dirección de avance del jugador.
		int df = fd - fo; // Calcula desplazamiento vertical.
		int dc = cd - co; // Calcula desplazamiento horizontal.
		
		if (df == direccion && Math.abs(dc) == 1) return true; // Permite movimiento simple en diagonal.
		
		if (df == 2 * direccion && Math.abs(dc) == 2) { // Verifica posible captura.
			int fm = (fo + fd) / 2; // Calcula fila intermedia.
			int cm = (co + cd) / 2; // Calcula columna intermedia.
			char rival = (jugador == 'A') ? 'B' : 'A'; // Determina símbolo rival.
			return t[fm][cm] == rival; // Permite captura si la casilla intermedia contiene rival.
		}
		return false;
	}
	
	public static void aplicarMovimiento(char[][] t, int fo, int co, int fd, int cd) {
		char pieza = t[fo][co]; // Guarda la pieza de origen.
		t[fo][co] = '.'; // Vacía la casilla original.
		t[fd][cd] = pieza; // Coloca la pieza en el destino.
		
		if (Math.abs(fd - fo) == 2) { // Verifica si hubo captura.
			int fm = (fo + fd) / 2; // Calcula fila de la pieza capturada.
			int cm = (co + cd) / 2; // Calcula columna de la pieza capturada.
			t[fm][cm] = '.'; // Elimina la pieza rival capturada.
		}
	}
	
	public static boolean existenMovimientos(char[][] t, char jugador) {
		return !obtenerMovimientos(t, jugador).isEmpty();
	}
	public static List<int[]> obtenerMovimientos(char[][] t, char jugador) {
		List<int[]> movimientos = new ArrayList<>();
		
		for (int fo = 0; fo < 8; fo++) { // Recorre filas origen.
			for (int co = 0; co < 8; co++) { // Recorre columnas origen.
				if (t[fo][co] == jugador) { // Verifica que haya pieza del jugador.
					for (int fd = 0; fd < 8; fd++) { // Recorre filas destino.
						for (int cd = 0; cd < 8; cd++) { // Recorre columnas destino.
							if (movimientoValido(t, jugador, fo, co, fd, cd)) { // Verifica movimiento válido.
								movimientos.add(new int[]{fo, co, fd, cd});
							}
						}
					}
				}
			}
		}
		
		return movimientos;
	}
	public static void registrarGanador(String modo, String ganador) throws IOException {
		String linea = modo + " -> " + ganador + System.lineSeparator(); // Construye línea.
		Files.writeString(ARCHIVO_PUNTAJES, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
	}
	
	public static void mostrarPuntuaciones() throws IOException {
		if (!Files.exists(ARCHIVO_PUNTAJES)) { // Verifica si el archivo existe.
			System.out.println("No hay puntuaciones registradas todavía.");
			return;
		}
		
		List<String> lineas = Files.readAllLines(ARCHIVO_PUNTAJES);
		System.out.println("\n=== HISTORIAL DE GANADORES ===");
		for (String linea : lineas) { // Recorre cada línea.
			System.out.println(linea);
		}
	}
}
