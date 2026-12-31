import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class ConciliacionPagos {
	enum Estado { CONCILIADA, DIFERENCIA, SIN_PAGO, SIN_FACTURA }

	record Partida(String numero, BigDecimal facturado, BigDecimal pagado) {
		Estado estado() {
			if (facturado == null) {
				return Estado.SIN_FACTURA;
			}
			if (pagado == null) {
				return Estado.SIN_PAGO;
			}
			boolean iguales = facturado.compareTo(pagado) == 0;
			return iguales ? Estado.CONCILIADA : Estado.DIFERENCIA;
		}
	}

	// Suma los importes de cada número y anota las líneas que no entiende
	static Map<String, BigDecimal> leer(List<String> lineas,
			List<String> errores) {
		Map<String, BigDecimal> importes = new TreeMap<>();
		for (int i = 0; i < lineas.size(); i++) {
			String[] campos = lineas.get(i).split(";", -1);
			try {
				if (campos.length != 2 || campos[0].isBlank()) {
					throw new IllegalArgumentException("faltan campos");
				}
				BigDecimal importe = new BigDecimal(campos[1].trim());
				importes.merge(campos[0].trim(), importe, BigDecimal::add);
			} catch (NumberFormatException e) {
				errores.add("línea " + (i + 1) + ": importe no numérico");
			} catch (IllegalArgumentException e) {
				errores.add("línea " + (i + 1) + ": " + e.getMessage());
			}
		}
		return importes;
	}

	static List<Partida> conciliar(Map<String, BigDecimal> facturas,
			Map<String, BigDecimal> pagos) {
		TreeSet<String> numeros = new TreeSet<>(facturas.keySet());
		numeros.addAll(pagos.keySet());  // unión ordenada y sin repetidos
		// Una partida por número, aunque falte la factura o el pago
		return numeros.stream()
				.map(n -> new Partida(n, facturas.get(n), pagos.get(n)))
				.toList();
	}

	public static void main(String[] args) throws IOException {
		List<String> errores = new ArrayList<>();
		List<String> emitidas = Files.readAllLines(Path.of("facturas.csv"));
		List<String> recibidos = Files.readAllLines(Path.of("banco.csv"));
		var facturas = leer(emitidas, errores);
		var pagos = leer(recibidos, errores);
		for (Partida p : conciliar(facturas, pagos)) {
			System.out.printf("%-6s %10s %10s  %s%n", p.numero(),
					p.facturado() == null ? "-" : p.facturado(),
					p.pagado() == null ? "-" : p.pagado(), p.estado());
		}
		errores.forEach(e -> System.out.println("Rechazada, " + e));
	}
}
