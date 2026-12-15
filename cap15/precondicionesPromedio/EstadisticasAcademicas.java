public class EstadisticasAcademicas {
	/**
	* Calcula el promedio de un conjunto de notas.
	* Precondicion: el arreglo no debe ser nulo y debe contener
	* al menos una calificacion.
	*/
	public static double calcularPromedio(double[] notas) {
		if (notas == null) {  // null: el arreglo no existe
			throw new IllegalArgumentException("El arreglo de notas no puede ser nulo.");
		}  // throw sale del método y avisa a quien lo llamó
		if (notas.length == 0) {
			throw new IllegalArgumentException("Debe existir al menos una nota.");
		}
		double suma = 0.0;
		for (double nota : notas) {
			suma += nota;
		}
		return suma / notas.length;
	}
	public static void main(String[] args) {
		double[] notas = {8.5, 7.0, 9.2};
		System.out.println("Promedio: " + calcularPromedio(notas));
	}
}
