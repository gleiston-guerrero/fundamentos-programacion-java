public class CertificadoDefectuoso {
	// Versión recibida: compila, pero contiene cuatro defectos
	// asistencias: 1 si asistió a la sesión, 0 si faltó
	// modalidad: "presencial" o "virtual"
	// devuelve true si corresponde entregar el certificado
	static boolean merece(int[] asistencias, String modalidad) {
		int presentes = 0;
		for (int i = 0; i < asistencias.length - 1; i++) {
			presentes = presentes + asistencias[i];
		}
		double porcentaje = presentes / asistencias.length * 100;
		if (modalidad == "virtual") {
			return porcentaje > 70;
		}
		return porcentaje > 80;
	}
}
