public class Bicicleta {
	private static int registradas = 0;  // uno solo, compartido por todas

	private final String codigo;         // identifica y nunca cambia
	private double kilometros;
	private boolean disponible;

	public Bicicleta(String codigo) {
		this(codigo, 0.0);               // delega en el otro constructor
	}

	public Bicicleta(String codigo, double kilometros) {
		if (codigo == null || codigo.isBlank()) {
			throw new IllegalArgumentException("El código es obligatorio.");
		}
		if (!Double.isFinite(kilometros) || kilometros < 0) {
			throw new IllegalArgumentException("Kilometraje no válido.");
		}
		this.codigo = codigo;
		this.kilometros = kilometros;
		this.disponible = true;
		registradas++;
	}

	public void entregar() {
		if (!disponible) {
			throw new IllegalStateException(codigo + " ya está en uso.");
		}
		disponible = false;
	}

	public void recibir(double recorridos) {
		if (disponible) {
			throw new IllegalStateException(codigo + " no estaba en uso.");
		}
		if (!Double.isFinite(recorridos) || recorridos < 0) {
			throw new IllegalArgumentException("Recorrido no válido.");
		}
		kilometros += recorridos;        // el kilometraje solo crece
		disponible = true;
	}

	public String getCodigo() { return codigo; }
	public double getKilometros() { return kilometros; }
	public boolean isDisponible() { return disponible; }
	public static int getRegistradas() { return registradas; }
}
