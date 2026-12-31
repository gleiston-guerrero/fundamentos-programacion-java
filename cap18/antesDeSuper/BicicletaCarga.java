// Necesita Java 25: comprueba el peso antes de llamar a super
public class BicicletaCarga extends Bicicleta {
	private final double pesoMaximo;     // en kilogramos

	public BicicletaCarga(String codigo, double pesoMaximo) {
		if (!Double.isFinite(pesoMaximo) || pesoMaximo <= 0) {
			throw new IllegalArgumentException("Peso no válido.");
		}
		this.pesoMaximo = pesoMaximo;    // el atributo ya tiene valor
		super(codigo);                   // después, la parte heredada
	}

	public double getPesoMaximo() { return pesoMaximo; }
}
