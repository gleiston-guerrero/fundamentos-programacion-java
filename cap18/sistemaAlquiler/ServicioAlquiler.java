import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ServicioAlquiler {
	private final List<Alquiler> alquileres = new ArrayList<>();
	private final PoliticaTarifa tarifa;

	public ServicioAlquiler(PoliticaTarifa tarifa) {
		this.tarifa = tarifa;            // la recibe: no elige cuál es
	}

	public Alquiler abrir(Socio socio, Bicicleta bicicleta,
			LocalDateTime inicio) {
		if (tieneAbierto(socio)) {
			throw new IllegalStateException("Ya tiene un alquiler abierto.");
		}
		Alquiler alquiler = new Alquiler(socio, bicicleta, tarifa, inicio);
		alquileres.add(alquiler);
		return alquiler;
	}

	public boolean tieneAbierto(Socio socio) {
		for (Alquiler alquiler : alquileres) {
			if (alquiler.estaAbierto() && alquiler.esDe(socio)) {
				return true;
			}
		}
		return false;
	}
}
