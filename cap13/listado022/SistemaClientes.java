public class SistemaClientes {
	public static void main(String[] args) {
		
		// Creación de un objeto de tipo Cliente
		Cliente cliente1 = new Cliente();
		
		// Asignación de valores a los campos
		cliente1.nombre = "Ana Torres";
		cliente1.edad = 30;
		cliente1.saldo = 2450.75;
		cliente1.activo = true;
		
		// Acceso a los campos
		System.out.println("Cliente: " + cliente1.nombre);
		System.out.println("Saldo disponible: " + cliente1.saldo);
		
		// Uso de un método de la clase
		cliente1.mostrarInformacion();
	}
}
