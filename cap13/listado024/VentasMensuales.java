import java.util.Scanner;

public class VentasMensuales {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Lee la cantidad de meses que se procesarán
		System.out.print("Ingrese número de meses: ");
		int n = sc.nextInt();
		
		// Valida que la cantidad de meses sea correcta
		while (n <= 0) {
			System.out.println("Error: la cantidad de meses debe ser mayor que cero.");
			System.out.print("Ingrese número de meses: ");
			n = sc.nextInt();
		}
		
		// Declara un arreglo dinámico con una posición por cada mes
		double[] ventas = new double[n];
		
		// Inicializa variables auxiliares
		double suma = 0;
		double mayor = -1;   // ninguna venta es negativa
		int mesMayor = 0;
		
		// Recorre el arreglo para capturar, acumular y comparar
		for (int i = 0; i < n; i++) {
			System.out.print("Venta del mes " + (i + 1) + ": ");
			ventas[i] = sc.nextDouble();
			
			// Acumula el total vendido
			suma += ventas[i];
			
			// Actualiza el mayor valor y la posición del mes
			if (ventas[i] > mayor) {
				mayor = ventas[i];
				mesMayor = i;
			}
		}
		
		// Calcula el promedio mensual
		double promedio = suma / n;
		
		// Presenta los resultados finales
		System.out.println("Total: " + suma);
		System.out.println("Promedio: " + promedio);
		System.out.println("Mayor venta en mes: " + (mesMayor + 1));
		
		sc.close();
	}
}
