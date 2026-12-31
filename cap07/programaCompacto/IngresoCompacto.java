void main() {
	int idEmpleado = 1024;
	String respuesta = IO.readln("Minutos de retraso: ");    // entrada
	int minutosTarde = Integer.parseInt(respuesta);
	int exceso = minutosTarde - 5;    // proceso
	IO.println("Empleado: " + idEmpleado);    // salida
	IO.println("Minutos sobre la tolerancia: " + exceso);
}
