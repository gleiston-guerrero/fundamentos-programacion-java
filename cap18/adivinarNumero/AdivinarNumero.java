import java.util.Random;
import java.util.Scanner;

public class AdivinarNumero {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		Random aleatorio = new Random();
		boolean jugarDeNuevo = true; // Controla si el usuario desea repetir la partida.
		
		System.out.println("╔══════════════════════════════════════╗");
		System.out.println("║      JUEGO: ADIVINAR EL NÚMERO       ║");
		System.out.println("╚══════════════════════════════════════╝");
		
		while (jugarDeNuevo) { // Repite el juego mientras el usuario quiera seguir jugando.
			int numeroSecreto = aleatorio.nextInt(100) + 1; // Genera un número secreto entre 1 y 100.
			int intento = 0; // Guarda el intento actual del jugador; se reemplaza en cada vuelta del ciclo.
			int cantidadIntentos = 0; // Cuenta cuántos intentos realiza el usuario.
			boolean acertado = false; // Indica si el jugador ya acertó el número.
			
			System.out.println("\nHe pensado un número entre 1 y 100.");
			System.out.println("Intenta descubrirlo siguiendo las pistas."); // Explica la dinámica del juego.
			
			while (!acertado) { // Repite intentos hasta que el jugador acierte.
				System.out.print("Ingrese su intento: ");
				
				while (!entrada.hasNextInt()) { // Verifica que el dato ingresado sea un entero.
					System.out.print("Entrada inválida. Ingrese un entero: ");
					entrada.next(); // Descarta el valor no válido.
				}
				
				intento = entrada.nextInt();
				cantidadIntentos++;
				
				if (intento < numeroSecreto) { // Comprueba si el intento es menor al número secreto.
					System.out.println("→ Demasiado bajo.");
				} else if (intento > numeroSecreto) { // Comprueba si el intento es mayor al número secreto.
					System.out.println("→ Demasiado alto.");
				} else { // Atiende el caso en que el jugador acierta.
					acertado = true; // Marca que el número fue descubierto.
					System.out.println("★ ¡Correcto! Descubrió el número en " + cantidadIntentos + " intento(s)."); // Felicita al jugador.
				}
			}
			
			System.out.print("¿Desea jugar otra vez? (s/n): "); // Pregunta si quiere otra partida.
			String respuesta = entrada.next().trim().toLowerCase();
			jugarDeNuevo = respuesta.equals("s"); // Determina si se repite el ciclo principal.
		}
		
		System.out.println("Gracias por jugar.");
		entrada.close();
	}
}
