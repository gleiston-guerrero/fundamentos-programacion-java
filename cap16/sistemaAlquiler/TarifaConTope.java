import java.math.BigDecimal;

public class TarifaConTope implements PoliticaTarifa {
	private final PoliticaTarifa base;   // cualquier otra política
	private final BigDecimal tope;

	public TarifaConTope(PoliticaTarifa base, BigDecimal tope) {
		this.base = base;
		this.tope = tope;
	}

	@Override
	public BigDecimal calcular(int minutos) {
		return base.calcular(minutos).min(tope);  // el menor de los dos
	}
}
