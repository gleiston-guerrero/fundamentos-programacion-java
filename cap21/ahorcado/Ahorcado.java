import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Ahorcado {
	public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		List<String> palabras = cargarPalabras("ahorcado_palabras.txt"); // se amplía sin recompilar
		
		if (palabras.isEmpty()) { // sin palabras, nextInt(0) lanzaría una excepción
			System.out.println("No hay palabras disponibles.");
			return;
		}
		
		boolean continuar = true; // empieza en true para jugar al menos una vez
		
		while (continuar) { // cada vuelta es una partida completa
			String secreta = palabras.get(aleatorio.nextInt(palabras.size())).toUpperCase(); // mayúsculas para comparar sin distinguir
			char[] progreso = inicializarProgreso(secreta);
			List<Character> usadas = new ArrayList<>(); // evita castigar dos veces la misma letra
			int fallos = 0; // se reinicia en cada partida
			int maxFallos = 6; // uno por cada parte del muñeco
			while (fallos < maxFallos && !palabraDescubierta(progreso)) { // termina al perder o al completarla
				System.out.println("\n╔══════════════════════════════════════╗");
				System.out.println("║              EL AHORCADO             ║");
				System.out.println("╚══════════════════════════════════════╝");
				System.out.println(dibujarAhorcado(fallos)); // el número de fallos elige el dibujo
				System.out.println("Palabra: " + new String(progreso));
				System.out.println("Letras usadas: " + usadas);
				System.out.print("Ingrese una letra: ");
				
				String texto = entrada.next().trim().toUpperCase();
				
				if (texto.length() != 1 || !Character.isLetter(texto.charAt(0))) { // exactamente un carácter, y debe ser letra
					System.out.println("Debe ingresar una sola letra.");
					continue; // no cuenta como fallo
				}
				
				char letra = texto.charAt(0); // charAt convierte el texto en char
				
				if (usadas.contains(letra)) {
					System.out.println("Esa letra ya fue usada.");
					continue; // no cuenta como fallo
				}
				
				usadas.add(letra); // solo llega aquí una letra válida y nueva
				boolean acierto = descubrirLetra(secreta, progreso, letra); // modifica progreso y avisa si hubo cambios
				
				if (!acierto) {
					fallos++;
					System.out.println("La letra no aparece.");
				} else {
					System.out.println("¡Bien! La letra aparece en la palabra.");
				}
			}
			
			System.out.println(dibujarAhorcado(fallos)); // el ciclo terminó sin mostrar el último cambio
			
			if (palabraDescubierta(progreso)) { // distingue cuál de las dos condiciones detuvo el ciclo
				System.out.println("¡Ganó! La palabra era: " + secreta);
			} else {
				System.out.println("Ha perdido. La palabra era: " + secreta);
			}
			System.out.print("¿Desea otra partida? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		entrada.close();
	}
	
	public static List<String> cargarPalabras(String nombreArchivo) throws IOException {
		List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));
		List<String> palabras = new ArrayList<>();
		
		for (String linea : lineas) {
			String limpia = linea.trim(); // un espacio invisible impediría acertar la palabra
			if (!limpia.isEmpty() && !limpia.startsWith("[")) { // los rótulos entre corchetes no son palabras
				palabras.add(limpia);
			}
		}
		
		return palabras;
	}
	
	public static char[] inicializarProgreso(String palabra) {
		char[] progreso = new char[palabra.length() * 2 - 1]; // n letras y n - 1 espacios entre ellas
		int indice = 0; // avanza distinto que i, porque también cuenta espacios
		
		for (int i = 0; i < palabra.length(); i++) {
			progreso[indice++] = '_'; // usa indice y después lo aumenta
			if (i < palabra.length() - 1) { // tras la última letra no va espacio
				progreso[indice++] = ' ';
			}
		}
		
		return progreso;
	}
	
	public static boolean descubrirLetra(String palabra, char[] progreso, char letra) {
		boolean encontrada = false;
		for (int i = 0; i < palabra.length(); i++) { // sin break: la letra puede repetirse
			if (palabra.charAt(i) == letra) {
				progreso[i * 2] = letra;
				encontrada = true;
			}
		}
		
		return encontrada;
	}
	
	public static boolean palabraDescubierta(char[] progreso) {
		for (char c : progreso) {
			if (c == '_') { // basta uno para que la partida siga
				return false;
			}
		}
		return true;
	}
	
	public static String dibujarAhorcado(int fallos) {
		String[] estados = {
			" +---+\n |   |\n     |\n     |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n     |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n |   |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|   |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|\\  |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|\\  |\n/    |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|\\  |\n/ \\  |\n     |\n========="
		};
		
		return estados[fallos];
	}
}
