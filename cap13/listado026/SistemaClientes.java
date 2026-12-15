import java.util.Scanner;

public class SistemaClientes {
	// Definición del registro (record) que representa a un cliente
	record Cliente(int id, String nombre, int edad, double saldo, boolean activo) {}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Lee la cantidad de clientes que se registrarán
		System.out.print("Ingrese la cantidad de clientes: ");
		int n = sc.nextInt();
		sc.nextLine(); // Limpia el salto de línea pendiente
		
		// Valida que la cantidad de clientes sea correcta
		while (n <= 0) {
			System.out.println("Error: la cantidad de clientes debe ser mayor que cero.");
			System.out.print("Ingrese la cantidad de clientes: ");
			n = sc.nextInt();
			sc.nextLine();
		}
		
		// Declara un arreglo de registros Cliente
		Cliente[] clientes = new Cliente[n];  // n casillas en null
		
		// Captura de datos de cada cliente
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
			// Construye el registro y lo almacena en el arreglo
			clientes[i] = new Cliente(id, nombre, edad, saldo, activo);
		}
		
		// Presenta los clientes registrados
		System.out.println("\n=== CLIENTES REGISTRADOS ===");
		for (Cliente c : clientes) {
			System.out.println(c.id() + " | " + c.nombre() + " | " + c.edad() + " años");
			System.out.println("  Saldo: " + c.saldo() + " | " + (c.activo() ? "Activo" : "Inactivo"));
		}
		
		sc.close();
	}
}
