public abstract class Informe {
	private final String titulo;

	protected Informe(String titulo) {   // solo lo llaman las subclases
		this.titulo = titulo;
	}

	// El orden de las partes es fijo: final impide redefinirlo
	public final String generar() {
		return "== " + titulo + " ==\n" + cuerpo() + "\n-- fin --";
	}

	protected abstract String cuerpo();  // cada subclase aporta el suyo
}
