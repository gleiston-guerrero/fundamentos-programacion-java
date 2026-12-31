package pintura;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Presupuesto(BigDecimal superficie, BigDecimal litros,
		int latas) {
	private static final BigDecimal LITROS_LATA = new BigDecimal("4");

	// Medidas en metros; un litro cubre 10 metros cuadrados por mano
	public static Presupuesto calcular(BigDecimal ancho, BigDecimal alto,
			BigDecimal huecos, int manos) {
		if (ancho.signum() <= 0 || alto.signum() <= 0) {
			throw new IllegalArgumentException(
					"El ancho y el alto deben ser mayores que cero.");
		}
		BigDecimal superficie = ancho.multiply(alto).subtract(huecos);
		if (huecos.signum() < 0 || superficie.signum() <= 0) {
			throw new IllegalArgumentException(
					"Los huecos deben ocupar menos que la pared.");
		}
		if (manos < 1) {
			throw new IllegalArgumentException("Se da al menos una mano.");
		}
		BigDecimal litros = superficie.multiply(BigDecimal.valueOf(manos))
				.movePointLeft(1);  // dividir entre 10 sin perder cifras
		int latas = litros.divide(LITROS_LATA, 0, RoundingMode.CEILING)
				.intValueExact();
		return new Presupuesto(superficie, litros, latas);
	}
}
