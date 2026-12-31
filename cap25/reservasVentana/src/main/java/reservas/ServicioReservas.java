package reservas;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ServicioReservas {
	private final RepositorioReservas repositorio;
	private final List<Reserva> reservas;

	public ServicioReservas(RepositorioReservas repositorio)
			throws IOException {
		this.repositorio = repositorio;
		this.reservas = new ArrayList<>(repositorio.cargar());
	}

	public void reservar(Reserva nueva) throws IOException {
		for (Reserva existente : reservas) {
			if (nueva.seSolapaCon(existente)) {
				throw new IllegalStateException("La sala está ocupada de "
						+ existente.inicio() + " a "
						+ existente.fin() + ".");
			}
		}
		List<Reserva> actualizadas = new ArrayList<>(reservas);
		actualizadas.add(nueva);
		repositorio.guardar(actualizadas);  // si falla, nada cambia
		reservas.add(nueva);
	}

	public List<Reserva> agenda(String sala, LocalDate fecha) {
		return reservas.stream()
				.filter(r -> r.sala().equals(sala)
						&& r.fecha().equals(fecha))
				.sorted(Comparator.comparing(Reserva::inicio))
				.toList();
	}
}
