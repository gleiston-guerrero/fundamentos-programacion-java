import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class InformeParadigmas {
	record Venta(String categoria, BigDecimal importe, boolean anulada) {}

	// Imperativo: se indica cada paso y se modifica el estado de un mapa
	static Map<String, BigDecimal> imperativo(List<Venta> ventas) {
		Map<String, BigDecimal> totales = new TreeMap<>();
		for (Venta v : ventas) {
			if (!v.anulada()) {
				BigDecimal previo = totales.get(v.categoria());
				if (previo == null) {
					previo = BigDecimal.ZERO;
				}
				totales.put(v.categoria(), previo.add(v.importe()));
			}
		}
		return totales;
	}

	// Orientado a objetos: el objeto protege sus datos y su regla
	static class Acumulador {
		private final Map<String, BigDecimal> totales = new TreeMap<>();

		void registrar(Venta v) {
			if (!v.anulada()) {
				totales.merge(v.categoria(), v.importe(), BigDecimal::add);
			}
		}

		Map<String, BigDecimal> totales() {
			return Map.copyOf(totales);
		}
	}

	// Funcional: se compone el resultado sin modificar ninguna variable
	static Map<String, BigDecimal> funcional(List<Venta> ventas) {
		return ventas.stream()
				.filter(v -> !v.anulada())
				.collect(Collectors.groupingBy(Venta::categoria, TreeMap::new,
						Collectors.reducing(BigDecimal.ZERO, Venta::importe,
								BigDecimal::add)));
	}

	public static void main(String[] args) {
		List<Venta> ventas = List.of(
				new Venta("Papelería", new BigDecimal("12.50"), false),
				new Venta("Libros", new BigDecimal("30.00"), false),
				new Venta("Papelería", new BigDecimal("7.25"), false),
				new Venta("Libros", new BigDecimal("18.90"), true),
				new Venta("Juegos", new BigDecimal("24.00"), true));
		Acumulador acumulador = new Acumulador();
		ventas.forEach(acumulador::registrar);

		Map<String, BigDecimal> totales = imperativo(ventas);
		System.out.println(totales);
		boolean coinciden = totales.equals(acumulador.totales())
				&& totales.equals(funcional(ventas));
		System.out.println("Coinciden: " + coinciden);
	}
}
