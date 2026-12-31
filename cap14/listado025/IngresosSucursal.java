import java.util.Scanner;

public class IngresosSucursal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Lee la cantidad de sucursales y periodos
		System.out.print("Ingrese la cantidad de sucursales: ");
		int filas = sc.nextInt();
		
		System.out.print("Ingrese la cantidad de periodos: ");
		int columnas = sc.nextInt();
		
		// Valida que ambas dimensiones sean correctas
		while (filas <= 0 || columnas <= 0) {
			System.out.println("Error: la cantidad de sucursales y periodos debe ser mayor que cero.");
			System.out.print("Ingrese la cantidad de sucursales: ");
			filas = sc.nextInt();
			System.out.print("Ingrese la cantidad de periodos: ");
			columnas = sc.nextInt();
		}
		
		// Declara la matriz de ingresos
		double[][] ingresos = new double[filas][columnas];
		
		double totalGeneral = 0;
		
		// Captura de datos y acumulación del total general
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				System.out.print("Ingreso [" + i + "][" + j + "]: ");
				ingresos[i][j] = sc.nextDouble();
				totalGeneral += ingresos[i][j];
			}
		}
		
		// Cálculo de totales por fila (sucursal)
		for (int i = 0; i < filas; i++) {
			// se reinicia en cada sucursal para no arrastrar la suma anterior
			double sumaFila = 0;
			for (int j = 0; j < columnas; j++) {
				sumaFila += ingresos[i][j];
			}
			System.out.println("Total sucursal " + (i + 1) + ": " + sumaFila);
		}
		
		// Cálculo de totales por columna (periodo)
		for (int j = 0; j < columnas; j++) {
			double sumaColumna = 0;
			for (int i = 0; i < filas; i++) {
				sumaColumna += ingresos[i][j];
			}
			System.out.println("Total periodo " + (j + 1) + ": " + sumaColumna);
		}
		
		// Presenta el total general
		System.out.println("Total general: " + totalGeneral);
		
		sc.close();
	}
}
