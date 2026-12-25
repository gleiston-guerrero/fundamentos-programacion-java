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
		List<String> palabras = cargarPalabras("ahorcado_palabras.txt"); // Carga las palabras desde archivo.
		
		if (palabras.isEmpty()) { // Verifica si la lista quedó vacía.
			System.out.println("No hay palabras disponibles.");
			return;
		}
		
		boolean continuar = true; // Controla si el usuario desea seguir.
		
		while (continuar) { // Repite partidas.
			String secreta = palabras.get(aleatorio.nextInt(palabras.size())).toUpperCase(); // Elige una palabra secreta.
			char[] progreso = inicializarProgreso(secreta);
			List<Character> usadas = new ArrayList<>(); // Guarda las letras ya intentadas.
			int fallos = 0; // Cuenta errores.
			int maxFallos = 6; // Establece el límite de fallos: uno por cada parte del muñeco.
			while (fallos < maxFallos && !palabraDescubierta(progreso)) { // Repite hasta ganar o perder.
				System.out.println("\n╔══════════════════════════════════════╗"); // Dibuja marco.
				System.out.println("║              EL AHORCADO             ║");
				System.out.println("╚══════════════════════════════════════╝");
				System.out.println(dibujarAhorcado(fallos)); // Dibuja el estado del muñeco.
				System.out.println("Palabra: " + new String(progreso));
				System.out.println("Letras usadas: " + usadas);
				System.out.print("Ingrese una letra: ");
				
				String texto = entrada.next().trim().toUpperCase();
				
				if (texto.length() != 1 || !Character.isLetter(texto.charAt(0))) { // Verifica validez de la entrada.
					System.out.println("Debe ingresar una sola letra.");
					continue; // Reinicia la iteración.
				}
				
				char letra = texto.charAt(0); // Extrae la letra ingresada.
				
				if (usadas.contains(letra)) { // Verifica repetición.
					System.out.println("Esa letra ya fue usada.");
					continue; // Reinicia la iteración.
				}
				
				usadas.add(letra); // Registra la nueva letra usada.
				boolean acierto = descubrirLetra(secreta, progreso, letra); // Intenta revelar la letra.
				
				if (!acierto) { // Evalúa si no hubo acierto.
					fallos++;
					System.out.println("La letra no aparece.");
				} else { // Atiende el caso de acierto.
					System.out.println("¡Bien! La letra aparece en la palabra.");
				}
			}
			
			System.out.println(dibujarAhorcado(fallos)); // Dibuja el estado final del muñeco.
			
			if (palabraDescubierta(progreso)) { // Evalúa si ganó.
				System.out.println("¡Ganó! La palabra era: " + secreta);
			} else { // Atiende derrota.
				System.out.println("Ha perdido. La palabra era: " + secreta);
			}
			System.out.print("¿Desea otra partida? (s/n): "); // Pregunta si se repite.
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // Decide continuidad.
		}
		
		entrada.close();
	}
	
	public static List<String> cargarPalabras(String nombreArchivo) throws IOException {
		List<String> lineas = Files.readAllLines(Path.of(nombreArchivo));
		List<String> palabras = new ArrayList<>();
		
		for (String linea : lineas) { // Recorre cada línea del archivo.
			String limpia = linea.trim(); // Elimina espacios sobrantes.
			if (!limpia.isEmpty() && !limpia.startsWith("[")) { // Descarta líneas vacías y encabezados de categoría.
				palabras.add(limpia);
			}
		}
		
		return palabras;
	}
	
	public static char[] inicializarProgreso(String palabra) {
		char[] progreso = new char[palabra.length() * 2 - 1]; // Reserva espacio para letras y espacios.
		int indice = 0; // Controla la posición en el arreglo de salida.
		
		for (int i = 0; i < palabra.length(); i++) { // Recorre la palabra original.
			progreso[indice++] = '_'; // Coloca un guion bajo por cada letra.
			if (i < palabra.length() - 1) { // Verifica si no es la última letra.
				progreso[indice++] = ' ';
			}
		}
		
		return progreso;
	}
	
	public static boolean descubrirLetra(String palabra, char[] progreso, char letra) {
		boolean encontrada = false; // Marca si la letra apareció.
		for (int i = 0; i < palabra.length(); i++) { // Recorre la palabra secreta.
			if (palabra.charAt(i) == letra) { // Comprueba coincidencia de letra.
				progreso[i * 2] = letra;
				encontrada = true; // Marca que hubo acierto.
			}
		}
		
		return encontrada;
	}
	
	public static boolean palabraDescubierta(char[] progreso) {
		for (char c : progreso) { // Recorre cada carácter visible.
			if (c == '_') { // Busca un guion pendiente.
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
			" +---+\n |   |\n O   |\n/|\\\\  |\n     |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|\\\\  |\n/    |\n     |\n=========",
			" +---+\n |   |\n O   |\n/|\\\\  |\n/ \\\\  |\n     |\n========="
		};
		
		return estados[fallos];
	}
}
