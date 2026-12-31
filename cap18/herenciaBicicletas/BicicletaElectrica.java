// Puede usarse en cualquier lugar donde se espera una Bicicleta
public class BicicletaElectrica extends Bicicleta {
	private static final int CARGA_MINIMA = 20;
	// porcentaje, de 0 a 100
	private int bateria;

	public BicicletaElectrica(String codigo, int bateria) {
		// primero, la parte heredada
		super(codigo);
		cargar(bateria);
	}

	public final void cargar(int porcentaje) {
		if (porcentaje < 0 || porcentaje > 100) {
			throw new IllegalArgumentException("Porcentaje no válido.");
		}
		bateria = porcentaje;
	}

	// añade una condición
	@Override
	public boolean isDisponible() {
		return super.isDisponible() && bateria >= CARGA_MINIMA;
	}

	@Override
	public void entregar() {
		if (bateria < CARGA_MINIMA) {
			throw new IllegalStateException(getCodigo() + " sin carga.");
		}
		// reutiliza la regla general
		super.entregar();
	}

	public int getBateria() {
		return bateria;
	}
}
