// Entidad compartida: solo datos, sin lógica de cálculo
record Estudiante(String nombre, double notaUno, double notaDos) {}
// Archivo: CoordinacionModulos.java (nombre de su única clase public)
public class CoordinacionModulos {
	
	public static double calcularPromedio(Estudiante e) {
		return (e.notaUno() + e.notaDos()) / 2.0;  // accesores del record
	}
	
	public static String determinarEstado(double promedio) {
		return promedio >= 7.0 ? "Aprobado" : "Reprobado";
	}
	public static void mostrarReporte(Estudiante e) {
		double promedio = calcularPromedio(e);
		String estado = determinarEstado(promedio);
		System.out.println("Estudiante: " + e.nombre());
		System.out.println("Promedio: " + promedio);
		System.out.println("Estado: " + estado);
	}
	public static void main(String[] args) {
		Estudiante estudiante = new Estudiante("Lucia", 8.5, 6.8);
		mostrarReporte(estudiante);
	}
}
