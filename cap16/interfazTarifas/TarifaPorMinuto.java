import java.math.BigDecimal;

public class TarifaPorMinuto implements PoliticaTarifa {
	private final BigDecimal precio;

	public TarifaPorMinuto(BigDecimal precio) {
		this.precio = precio;
	}

	@Override
	public BigDecimal calcular(int minutos) {
		return precio.multiply(BigDecimal.valueOf(minutos));
	}
}
