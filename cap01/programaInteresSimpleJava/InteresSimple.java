import java.util.Scanner; // permite usar Scanner sin su ruta completa

public class InteresSimple { // se guarda en InteresSimple.java
	public static void main(String[] args) {  // la ejecución empieza aquí
		Scanner scanner = new Scanner(System.in);  // lee del teclado
		// nextDouble usa la configuración regional: 2,5 o 2.5 según el equipo
		// Cada variable se declara (tipo y nombre) antes de usarla
		double capital;
		double tasaInteres;
		double tiempo;
		double interes;
		double montoFinal;
		// print deja el cursor en la misma línea del mensaje
		System.out.print("Ingrese el capital: ");
		capital = scanner.nextDouble();  // espera y lee un double
		
		System.out.print("Ingrese la tasa de interés (%): ");
		tasaInteres = scanner.nextDouble();
		
		System.out.print("Ingrese el tiempo: ");
		tiempo = scanner.nextDouble();
		// Primero se pasa el porcentaje a tasa decimal (paréntesis)
		interes = capital * (tasaInteres / 100) * tiempo;
		montoFinal = capital + interes;
		// + une el texto con el valor; println sí salta de línea
		System.out.println("Interes generado: " + interes);
		System.out.println("Monto final: " + montoFinal);
		
		scanner.close();  // libera el teclado al terminar
	}
}
