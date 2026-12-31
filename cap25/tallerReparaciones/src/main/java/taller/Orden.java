package taller;

import java.math.BigDecimal;
import java.time.LocalDate;

// El costo es null hasta que termina la reparación
public record Orden(int numero, String cliente, String equipo, String falla,
		LocalDate recibida, Estado estado, BigDecimal costo) {
	public Orden conEstado(Estado nuevo, BigDecimal costo) {
		return new Orden(numero, cliente, equipo, falla, recibida, nuevo,
				costo);
	}
}
