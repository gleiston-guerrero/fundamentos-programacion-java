public class AnalisisNotas {
	
	public static double calcularPromedio(double n1, double n2, double n3) {
		return (n1 + n2 + n3) / 3.0;
	}
	
	public static String determinarEstado(double promedio) {
		return promedio >= 7.0 ? "Aprobado" : "Reprobado";
	}
	
	public static void main(String[] args) {
		double promedio = calcularPromedio(8.5, 6.0, 9.0);
		String estado = determinarEstado(promedio);
		
		System.out.println("Promedio: " + promedio);
		System.out.println("Estado: " + estado);
	}
}
