// Archivo: Cliente.java

public record Cliente(
	int id, 
	String nombre, 
	int edad, 
	double saldo, 
	boolean activo
) {}
