public class PrimerIngreso {
	public static void main(String[] args) {
		int idEmpleado = 1024;    // datos de entrada
		int minutosTarde = 7;
		int exceso = minutosTarde - 5;    // proceso: 5 minutos de tolerancia
		System.out.println("Empleado: " + idEmpleado);    // salida
		System.out.println("Minutos sobre la tolerancia: " + exceso);
	}
}
