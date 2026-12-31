import java.util.Random;
import java.util.Scanner;

public class CaraOCruz {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean continuar = true; // empieza en true para jugar al menos una vez
		int aciertos = 0; // fuera del while: se conserva entre rondas
		int fallos = 0;
		
		while (continuar) { // cada vuelta es una ronda
			System.out.println("\n╔══════════════════════════════════════╗");
			System.out.println("║               CARA O CRUZ            ║");
			System.out.println("╚══════════════════════════════════════╝");
			System.out.print("Elija [C]ara o [X]ruz: ");
			String eleccion = entrada.next().trim().toUpperCase();
			
			if (!eleccion.equals("C") && !eleccion.equals("X")) { // toUpperCase ya igualó mayúsculas y minúsculas
				System.out.println("Debe elegir C o X.");
				continue; // la ronda no válida no altera el marcador
			}
			
			// nextBoolean() basta porque la moneda solo tiene dos caras
			boolean moneda = aleatorio.nextBoolean(); // dos resultados posibles, igual de probables
			String resultado = moneda ? "Cara" : "Cruz"; // true representa cara
			String dibujo = moneda
			? "   _______\n /       \\\n|  CARA  |\n \\_______/" // \n separa las filas del dibujo
			: "   _______\n /       \\\n|  CRUZ  |\n \\_______/";
			
			System.out.println(dibujo);
			System.out.println("Resultado del lanzamiento: " + resultado);
			
			if ((eleccion.equals("C") && moneda) || (eleccion.equals("X") && !moneda)) { // coinciden la elección y la moneda
				aciertos++;
				System.out.println("¡Adivinó correctamente!");
			} else {
				fallos++;
				System.out.println("No acertó esta vez.");
			}
			
			System.out.println("Marcador → Aciertos: " + aciertos + " | Fallos: " + fallos);
			System.out.print("¿Desea continuar? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			continuar = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		System.out.println("Juego terminado.");
		entrada.close();
	}
}
