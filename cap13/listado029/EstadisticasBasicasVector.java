import java.util.Scanner;

public class EstadisticasBasicasVector {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n;
		
		// ---------------------------------------------------------
		// Validación de la cantidad de datos
		// Se exige al menos 2 valores para que el análisis tenga sentido
		// ---------------------------------------------------------
		System.out.print("Ingrese la cantidad de datos (n): ");
		n = sc.nextInt();
		
		while (n < 2) {
			System.out.println("Error: la cantidad de valores debe ser mayor o igual que 2. Intente de nuevo.");
			System.out.print("Ingrese la cantidad de datos (n): ");
			n = sc.nextInt();
		}
		
		// ---------------------------------------------------------
		// Declaración del arreglo y de las variables acumuladoras
		// ---------------------------------------------------------
		double[] datos = new double[n];
		double suma = 0;
		double sumaCuadrados = 0;
		double promedio;
		double varianza;
		double desviacion;
		
		// ---------------------------------------------------------
		// Primer recorrido:
		// lectura de los datos y acumulación de la suma total
		// ---------------------------------------------------------
		for (int i = 0; i < n; i++) {
			System.out.print("Ingrese el dato " + (i + 1) + ": ");
			datos[i] = sc.nextDouble();
			suma += datos[i];
		}
		
		// ---------------------------------------------------------
		// Cálculo del promedio
		// ---------------------------------------------------------
		promedio = suma / n;
		
		// ---------------------------------------------------------
		// Segundo recorrido:
		// acumulación de las diferencias cuadráticas respecto del promedio
		// ---------------------------------------------------------
		for (int i = 0; i < n; i++) {
			sumaCuadrados += Math.pow(datos[i] - promedio, 2); // ^2
		}
		
		// ---------------------------------------------------------
		// Cálculo de la varianza poblacional y la desviación estándar
		// ---------------------------------------------------------
		varianza = sumaCuadrados / n;
		desviacion = Math.sqrt(varianza);
		
		// ---------------------------------------------------------
		// Presentación de resultados
		// ---------------------------------------------------------
		System.out.println("\n=== RESULTADOS ESTADÍSTICOS ===");
		System.out.println("Promedio: " + promedio);
		System.out.println("Varianza: " + varianza);
		System.out.println("Desviación estándar: " + desviacion);
		
		sc.close();
	}
}
