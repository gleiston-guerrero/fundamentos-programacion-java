package inscripcion;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

public record Solicitud(String nombre, String correo, LocalDate nacimiento,
		String modalidad, boolean aceptaNormas) {
	public enum Campo { NOMBRE, CORREO, NACIMIENTO, MODALIDAD, NORMAS }

	private static final int EDAD_MINIMA = 16;

	// Todos los errores a la vez; el mapa vacío significa que es válida
	public Map<Campo, String> errores(LocalDate hoy) {
		Map<Campo, String> errores = new EnumMap<>(Campo.class);
		if (nombre == null || nombre.isBlank()) {
			errores.put(Campo.NOMBRE, "Escriba su nombre.");
		}
		if (correo == null
				|| !correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s.]+")) {
			errores.put(Campo.CORREO, "Use la forma nombre@dominio.com.");
		}
		if (nacimiento == null) {
			errores.put(Campo.NACIMIENTO, "Elija una fecha.");
		} else if (nacimiento.isAfter(hoy.minusYears(EDAD_MINIMA))) {
			errores.put(Campo.NACIMIENTO,
					"Debe tener " + EDAD_MINIMA + " años cumplidos.");
		}
		if (modalidad == null) {
			errores.put(Campo.MODALIDAD, "Elija una modalidad.");
		}
		if (!aceptaNormas) {
			errores.put(Campo.NORMAS, "Es necesario aceptar las normas.");
		}
		return errores;
	}
}
