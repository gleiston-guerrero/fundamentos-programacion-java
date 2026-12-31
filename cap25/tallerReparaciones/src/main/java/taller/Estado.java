package taller;

public enum Estado {
	RECIBIDA("Recibida"), EN_REPARACION("En reparación"), LISTA("Lista"),
	ENTREGADA("Entregada");

	private final String texto;

	Estado(String texto) {
		this.texto = texto;
	}

	// El orden de la declaración es el recorrido de una reparación
	public Estado siguiente() {
		if (this == ENTREGADA) {
			throw new IllegalStateException("La orden ya se entregó.");
		}
		return values()[ordinal() + 1];
	}

	@Override
	public String toString() { return texto; }
}
