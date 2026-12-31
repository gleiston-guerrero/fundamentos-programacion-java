package tablero;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Tablero {
	public enum Estado { PENDIENTE, EN_CURSO, TERMINADA }

	public static final int LIMITE_EN_CURSO = 3;
	private final Map<Estado, List<String>> columnas =
			new EnumMap<>(Estado.class);

	public Tablero() {
		for (Estado estado : Estado.values()) {
			columnas.put(estado, new ArrayList<>());
		}
	}

	public List<String> tareas(Estado estado) {
		return List.copyOf(columnas.get(estado));
	}

	public Estado estado(String tarea) {
		for (Estado estado : Estado.values()) {
			if (columnas.get(estado).contains(tarea)) {
				return estado;
			}
		}
		return null;
	}

	public void agregar(String tarea) {
		if (tarea.isBlank() || estado(tarea) != null) {
			throw new IllegalArgumentException(
					"Escriba una tarea que no esté en el tablero.");
		}
		columnas.get(Estado.PENDIENTE).add(tarea);
	}

	public boolean admite(Estado destino) {
		return destino != Estado.EN_CURSO
				|| columnas.get(destino).size() < LIMITE_EN_CURSO;
	}

	public void mover(String tarea, Estado destino) {
		Estado origen = estado(tarea);
		if (origen == null || origen == destino) {
			return;  // no hay nada que mover
		}
		if (!admite(destino)) {
			throw new IllegalStateException("Termine antes una de las "
					+ LIMITE_EN_CURSO + " tareas en curso.");
		}
		columnas.get(origen).remove(tarea);
		columnas.get(destino).add(tarea);
	}
}
