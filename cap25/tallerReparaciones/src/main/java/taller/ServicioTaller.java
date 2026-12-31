package taller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ServicioTaller {
	private final OrdenDAO ordenes;

	public ServicioTaller(OrdenDAO ordenes) {
		this.ordenes = ordenes;
	}

	public List<Orden> listar() throws SQLException {
		return ordenes.listar();
	}

	public void recibir(String cliente, String equipo, String falla)
			throws SQLException {
		if (cliente.isBlank() || equipo.isBlank() || falla.isBlank()) {
			throw new IllegalArgumentException(
					"Complete el cliente, el equipo y la falla.");
		}
		ordenes.insertar(cliente.trim(), equipo.trim(), falla.trim(),
				LocalDate.now());
	}

	// Al quedar lista se fija el costo, que ya no cambia
	public static boolean pideCosto(Orden orden) {
		return orden.estado() == Estado.EN_REPARACION;
	}

	public void avanzar(Orden orden, BigDecimal costo) throws SQLException {
		Estado nuevo = orden.estado().siguiente();
		BigDecimal definitivo = orden.costo();
		if (pideCosto(orden)) {
			if (costo == null || costo.signum() < 0 || costo.scale() > 2) {
				throw new IllegalArgumentException(
						"Indique el costo, con dos decimales como máximo.");
			}
			definitivo = costo;
		}
		ordenes.actualizar(orden.conEstado(nuevo, definitivo));
	}
}
