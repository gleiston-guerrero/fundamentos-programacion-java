import java.util.ArrayList;
import java.util.List;

public class Estacion {
	// Composición: la estación crea sus anclajes y nadie más los recibe
	private static class Anclaje {
		private Bicicleta ocupante;      // agregación: puede ser null
	}

	private final String nombre;
	private final List<Anclaje> anclajes = new ArrayList<>();

	public Estacion(String nombre, int capacidad) {
		if (capacidad <= 0) {
			throw new IllegalArgumentException("Capacidad no válida.");
		}
		this.nombre = nombre;
		for (int i = 0; i < capacidad; i++) {
			anclajes.add(new Anclaje());
		}
	}

	public void anclar(Bicicleta bicicleta) {
		for (Anclaje anclaje : anclajes) {
			if (anclaje.ocupante == null) {
				anclaje.ocupante = bicicleta;
				return;
			}
		}
		throw new IllegalStateException(nombre + " está llena.");
	}

	public Bicicleta retirar() {
		for (Anclaje anclaje : anclajes) {
			if (anclaje.ocupante != null) {
				Bicicleta bicicleta = anclaje.ocupante;
				bicicleta.entregar();    // si lanza, el anclaje no cambia
				anclaje.ocupante = null; // el anclaje queda libre
				return bicicleta;
			}
		}
		throw new IllegalStateException(nombre + " está vacía.");
	}

	public int libres() {
		int total = 0;
		for (Anclaje anclaje : anclajes) {
			if (anclaje.ocupante == null) {
				total++;
			}
		}
		return total;
	}
}
