class ClienteValidado {
	String nombre;
	int edad;
	double saldo;
	
	// Asigna la edad solo si es válida; si no, conserva la anterior
	void setEdad(int edad) {
		if (edad >= 0 && edad <= 120) {
			this.edad = edad;
		} else {
			System.out.println("Error: edad inválida.");
		}
	}
	
	// Método para asignar saldo con validación
	void setSaldo(double saldo) {
		if (saldo >= 0) {
			this.saldo = saldo;
		} else {
			System.out.println("Error: saldo no puede ser negativo.");
		}
	}
}
// Archivo: ValidacionCliente.java (nombre de su única clase public)
public class ValidacionCliente {
	public static void main(String[] args) {
		ClienteValidado c = new ClienteValidado();
		// el nombre se asigna directamente, sin validación
		c.nombre = "Carlos Pérez";
		// Intento de asignación inválida
		c.setEdad(-5);       // Genera error
		c.setSaldo(1500.0);  // Correcto
		
		System.out.println("Cliente: " + c.nombre);
		System.out.println("Edad: " + c.edad);
		System.out.println("Saldo: " + c.saldo);
	}
}
