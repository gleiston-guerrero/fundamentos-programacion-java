public class BicicletaElectrica extends Bicicleta {
	private static final int CARGA_MINIMA = 20;
	private int bateria;                 // porcentaje, de 0 a 100

	public BicicletaElectrica(String codigo, int bateria) {
		super(codigo);                   // primero, la parte heredada
		cargar(bateria);
	}

	public final void cargar(int porcentaje) {
		if (porcentaje < 0 || porcentaje > 100) {
			throw new IllegalArgumentException("Porcentaje no válido.");
		}
		bateria = porcentaje;
	}

	@Override
	public boolean isDisponible() {      // añade una condición
		return super.isDisponible() && bateria >= CARGA_MINIMA;
	}

	@Override
	public void entregar() {
		if (bateria < CARGA_MINIMA) {
			throw new IllegalStateException(getCodigo() + " sin carga.");
		}
		super.entregar();                // reutiliza la regla general
	}

	public int getBateria() { return bateria; }
}
