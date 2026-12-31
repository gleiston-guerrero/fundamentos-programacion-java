/**
* Clase que representa la entidad Cliente
* Integra múltiples atributos (datos heterogéneos)
*/
class Cliente {   // sin public: puede compartir archivo con otra clase
	String nombre;     // Campo de tipo cadena
	int edad;          // Campo de tipo entero
	double saldo;      // Campo de tipo real
	boolean activo;    // Campo booleano
	
	// Método para mostrar información del cliente
	void mostrarInformacion() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + edad);
		System.out.println("Saldo: " + saldo);
		System.out.println("Estado: " + (activo ? "Activo" : "Inactivo"));
	}
}
