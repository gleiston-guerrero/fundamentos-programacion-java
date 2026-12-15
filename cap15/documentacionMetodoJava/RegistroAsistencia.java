public class RegistroAsistencia {
	// La herramienta javadoc convierte este bloque en páginas HTML
	/**
	* Determina si un estudiante aprueba por asistencia.
	*
	* Precondicion:
	* - totalClases debe ser mayor que cero.
	* - asistencias no puede ser negativa ni superar totalClases.
	*
	* Postcondicion:
	* - devuelve true si el porcentaje de asistencia es al menos 70%.
	*
	* @param asistencias cantidad de clases asistidas
	* @param totalClases cantidad total de clases programadas
	* @return true si cumple el minimo de asistencia; false en caso contrario
	* @throws IllegalArgumentException si los datos son inconsistentes
	*/
	public static boolean apruebaPorAsistencia(int asistencias, int totalClases) {
		if (totalClases <= 0) {
			throw new IllegalArgumentException("El total de clases debe ser mayor que cero.");
		}
		if (asistencias < 0 || asistencias > totalClases) {
			throw new IllegalArgumentException("La cantidad de asistencias es inconsistente.");
		}
		// Multiplicar primero por 100.0 evita la división entera
		double porcentaje = (asistencias * 100.0) / totalClases;
		return porcentaje >= 70.0;
	}
}
