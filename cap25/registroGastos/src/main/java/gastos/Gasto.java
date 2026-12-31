package gastos;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Gasto(LocalDate fecha, String categoria, BigDecimal importe,
		String detalle) {
	public Gasto {
		if (importe.signum() <= 0 || importe.scale() > 2) {
			throw new IllegalArgumentException(
					"El importe debe ser positivo, con dos decimales.");
		}
	}

	// El detalle va al final: puede contener el propio separador
	public String aLinea() {
		return fecha + ";" + categoria + ";" + importe + ";" + detalle;
	}

	public static Gasto deLinea(String linea) {
		String[] c = linea.split(";", 4);  // como máximo cuatro partes
		return new Gasto(LocalDate.parse(c[0]), c[1], new BigDecimal(c[2]),
				c[3]);
	}
}
