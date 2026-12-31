public class CertificadoAsistencia {
	// constantes con nombre: cambiar un mínimo no exige tocar la lógica
	private static final int MINIMO_PRESENCIAL = 80;
	private static final int MINIMO_VIRTUAL = 70;

	/**
	 * Indica si la asistencia alcanza el porcentaje mínimo de la modalidad.
	 *
	 * @param asistencias una posición por sesión; true si asistió
	 * @param modalidad "presencial" o "virtual"
	 * @return true si el porcentaje es igual o mayor que el mínimo
	 * @throws IllegalArgumentException si no hay sesiones o la modalidad
	 *         no es una de las dos previstas
	 */
	static boolean merece(boolean[] asistencias, String modalidad) {
		if (asistencias.length == 0) {
			throw new IllegalArgumentException("No hay sesiones.");
		}
		// Se comparan productos enteros, sin dividir ni redondear
		return contar(asistencias) * 100
				>= minimo(modalidad) * asistencias.length;
	}

	private static int contar(boolean[] asistencias) {
		int presentes = 0;
		for (boolean asistio : asistencias) {
			if (asistio) {
				presentes++;
			}
		}
		return presentes;
	}

	private static int minimo(String modalidad) {
		return switch (modalidad) {
			case "presencial" -> MINIMO_PRESENCIAL;
			case "virtual" -> MINIMO_VIRTUAL;
			default ->
				throw new IllegalArgumentException("Modalidad no válida.");
		};
	}
}
