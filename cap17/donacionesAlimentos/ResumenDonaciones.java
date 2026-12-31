import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Resultado de procesar un registro de donaciones. */
public record ResumenDonaciones(
		Map<String, Integer> kilosPorProducto, Set<String> donantes,
		List<Donacion> porCaducidad, List<String> rechazadas) {
	public ResumenDonaciones {
		// ordena una copia para no alterar la lista recibida
		porCaducidad = new ArrayList<>(porCaducidad);
		porCaducidad.sort(Comparator.comparing(Donacion::caducidad)
			.thenComparing(Donacion::producto));
	}

	void mostrar() {
		System.out.println("Kilos por producto: " + kilosPorProducto);
		System.out.println("Donantes: " + donantes);
		System.out.println("Entregar primero:");
		for (Donacion d : porCaducidad) {
			System.out.println("  " + d.caducidad() + "  " + d.producto()
				+ ", " + d.kilos() + " kg");
		}
		System.out.println("Líneas rechazadas: " + rechazadas.size());
		for (String motivo : rechazadas) {
			System.out.println("  " + motivo);
		}
	}
}
