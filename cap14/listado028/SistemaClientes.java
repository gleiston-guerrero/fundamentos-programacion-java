// Archivo: SistemaClientes.java

import java.util.Scanner;

public class SistemaClientes {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Lee la cantidad de clientes
		System.out.print("Ingrese la cantidad de clientes: ");
		int n = sc.nextInt();
		sc.nextLine();
		
		// Valida que la cantidad sea correcta
		while (n <= 0) {
			System.out.println("Error: la cantidad de clientes debe ser mayor que cero.");
			System.out.print("Ingrese la cantidad de clientes: ");
			n = sc.nextInt();
			sc.nextLine();
		}
		
		// Declara un arreglo de registros Cliente
		Cliente[] clientes = new Cliente[n];
		
		// Captura de datos
		for (int i = 0; i < n; i++) {
			System.out.println("\nCliente " + (i + 1));
			
			System.out.print("Id: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Nombre: ");
			String nombre = sc.nextLine();
			
			System.out.print("Edad: ");
			int edad = sc.nextInt();
			while (edad < 0) {
				System.out.println("Error: la edad debe ser mayor o igual que cero.");
				System.out.print("Edad: ");
				edad = sc.nextInt();
			}
			
			System.out.print("Saldo: ");
			double saldo = sc.nextDouble();
			while (saldo < 0) {
				System.out.println("Error: el saldo debe ser mayor o igual que cero.");
				System.out.print("Saldo: ");
				saldo = sc.nextDouble();
			}
			
			System.out.print("Activo (true/false): ");
			boolean activo = sc.nextBoolean();
			sc.nextLine();
			
			// Construye el registro
			clientes[i] = new Cliente(id, nombre, edad, saldo, activo);
		}
		
		// Presentación de resultados
		System.out.println("\n=== CLIENTES REGISTRADOS ===");
		for (int i = 0; i < clientes.length; i++) {
			System.out.println("Cliente " + (i + 1));
			System.out.println("Id: " + clientes[i].id());
			System.out.println("Nombre: " + clientes[i].nombre());
			System.out.println("Edad: " + clientes[i].edad());
			System.out.println("Saldo: " + clientes[i].saldo());
			System.out.println("Estado: " + (clientes[i].activo() ? "Activo" : "Inactivo"));
			System.out.println();
		}
		
		sc.close();
	}
}
