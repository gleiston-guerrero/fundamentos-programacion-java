import java.util.Random;
import java.util.Scanner;

public class AdivinarNumero {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean jugarDeNuevo = true; // empieza en true para que haya al menos una partida
		
		System.out.println("╔══════════════════════════════════════╗");
		System.out.println("║      JUEGO: ADIVINAR EL NÚMERO       ║");
		System.out.println("╚══════════════════════════════════════╝");
		
		// Dos ciclos anidados: el externo controla las partidas y el interno, los intentos.
		// Cada uno termina con su propia variable booleana.
		while (jugarDeNuevo) { // cada vuelta es una partida completa
			int numeroSecreto = aleatorio.nextInt(100) + 1; // nextInt(100) da de 0 a 99; se suma 1
			int intento = 0; // Guarda el intento actual del jugador; se reemplaza en cada vuelta del ciclo.
			int cantidadIntentos = 0; // se reinicia en cada partida
			boolean acertado = false; // bandera que detiene el ciclo interno
			
			System.out.println("\nHe pensado un número entre 1 y 100.");
			System.out.println("Intenta descubrirlo siguiendo las pistas.");
			
			while (!acertado) { // el número de vueltas depende del jugador
				System.out.print("Ingrese su intento: ");
				
				// hasNextInt() mira el siguiente dato sin consumirlo
				while (!entrada.hasNextInt()) { // evita una excepción si se escribe texto
					System.out.print("Entrada inválida. Ingrese un entero: ");
					entrada.next(); // sin esta línea el ciclo no terminaría nunca
				}
				
				intento = entrada.nextInt();
				cantidadIntentos++;
				
				if (intento < numeroSecreto) { // la pista reduce el intervalo por abajo
					System.out.println("→ Demasiado bajo.");
				} else if (intento > numeroSecreto) { // la pista lo reduce por arriba
					System.out.println("→ Demasiado alto.");
				} else { // ni menor ni mayor: solo queda igual
					acertado = true; // la condición del while dejará de cumplirse
					System.out.println("★ ¡Correcto! Descubrió el número en " + cantidadIntentos + " intento(s).");
				}
			}
			
			System.out.print("¿Desea jugar otra vez? (s/n): ");
			String respuesta = entrada.next().trim().toLowerCase();
			jugarDeNuevo = respuesta.equals("s"); // cualquier respuesta distinta de s termina
		}
		
		System.out.println("Gracias por jugar.");
		entrada.close();
	}
}
