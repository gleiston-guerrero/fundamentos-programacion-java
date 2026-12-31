package reservas;

import java.io.IOException;
import java.util.List;

public interface RepositorioReservas {
	List<Reserva> cargar() throws IOException;
	void guardar(List<Reserva> reservas) throws IOException;
}
