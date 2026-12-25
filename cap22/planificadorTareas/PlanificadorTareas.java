import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PlanificadorTareas {
	record Tarea(String nombre, int dias, List<String> requiere) {}

	private final Map<String, Tarea> tareas = new LinkedHashMap<>();
	private final Map<String, List<String>> sucesoras =
			new LinkedHashMap<>();
	private final List<String> orden = new ArrayList<>();
	private final Map<String, Integer> inicio = new LinkedHashMap<>();
	private final Map<String, Integer> holgura = new LinkedHashMap<>();
	private int duracion = 0;

	PlanificadorTareas(Collection<Tarea> lista) {
		for (Tarea t : lista) {
			if (t.dias() < 0 || tareas.put(t.nombre(), t) != null) {
				throw error("Tarea no válida: " + t.nombre());
			}
			sucesoras.put(t.nombre(), new ArrayList<>());
		}
		for (Tarea t : lista) {
			for (String previa : t.requiere()) {
				if (!tareas.containsKey(previa)) {
					throw error("No existe " + previa);
				}
				sucesoras.get(previa).add(t.nombre());
			}
		}
		ordenar();
		calcularHolguras();
	}

	private static IllegalArgumentException error(String mensaje) {
		return new IllegalArgumentException(mensaje);
	}

	// Orden topológico: una tarea se procesa cuando no le quedan previas
	private void ordenar() {
		Map<String, Integer> pendientes = new LinkedHashMap<>();
		Deque<String> listas = new ArrayDeque<>();
		for (Tarea t : tareas.values()) {
			pendientes.put(t.nombre(), t.requiere().size());
			inicio.put(t.nombre(), 0);
			if (t.requiere().isEmpty()) {
				listas.add(t.nombre());
			}
		}
		while (!listas.isEmpty()) {
			String actual = listas.remove();
			orden.add(actual);
			int fin = inicio.get(actual) + tareas.get(actual).dias();
			duracion = Math.max(duracion, fin);
			for (String s : sucesoras.get(actual)) {
				inicio.merge(s, fin, Math::max);  // la previa más tardía
				if (pendientes.merge(s, -1, Integer::sum) == 0) {
					listas.add(s);
				}
			}
		}
		if (orden.size() < tareas.size()) {
			throw error("Las dependencias forman un ciclo.");
		}
	}

	// Recorrido inverso: retraso posible sin mover el final
	private void calcularHolguras() {
		for (int i = orden.size() - 1; i >= 0; i--) {
			String actual = orden.get(i);
			int finMaximo = duracion;
			for (String s : sucesoras.get(actual)) {
				finMaximo = Math.min(finMaximo,
						inicio.get(s) + holgura.get(s));
			}
			int inicioMaximo = finMaximo - tareas.get(actual).dias();
			holgura.put(actual, inicioMaximo - inicio.get(actual));
		}
	}

	int duracion() { return duracion; }
	int inicio(String tarea) { return inicio.get(tarea); }
	int holgura(String tarea) { return holgura.get(tarea); }

	public static void main(String[] args) {
		PlanificadorTareas plan = new PlanificadorTareas(List.of(
				new Tarea("Requisitos", 3, List.of()),
				new Tarea("Diseño", 4, List.of("Requisitos")),
				new Tarea("Datos", 5, List.of("Diseño")),
				new Tarea("Pantallas", 6, List.of("Diseño")),
				new Tarea("Manual", 4, List.of("Diseño")),
				new Tarea("Integración", 2, List.of("Datos", "Pantallas")),
				new Tarea("Pruebas", 3, List.of("Integración"))));
		for (String t : plan.orden) {
			int inicio = plan.inicio(t);
			int fin = inicio + plan.tareas.get(t).dias();
			String marca = plan.holgura(t) == 0 ? "  crítica" : "";
			System.out.printf("%-12s inicio %2d  fin %2d  holgura %d%s%n",
					t, inicio, fin, plan.holgura(t), marca);
		}
		System.out.println("Duración: " + plan.duracion() + " días");
	}
}
