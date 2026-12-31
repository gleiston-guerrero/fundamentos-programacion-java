package reservas;

import java.time.LocalDate;
import java.time.LocalTime;

public record Reserva(String sala, LocalDate fecha, LocalTime inicio,
		LocalTime fin, String responsable) {
	// Constructor compacto: ninguna reserva inválida llega a existir
	public Reserva {
		if (sala.isBlank() || responsable.isBlank()) {
			throw new IllegalArgumentException("Faltan datos.");
		}
		if (sala.contains(";") || responsable.contains(";")) {
			throw new IllegalArgumentException("Sobra un punto y coma.");
		}
		if (!inicio.isBefore(fin)) {
			throw new IllegalArgumentException("Horario no válido.");
		}
	}

	public boolean seSolapaCon(Reserva otra) {
		return sala.equals(otra.sala) && fecha.equals(otra.fecha)
				&& inicio.isBefore(otra.fin) && otra.inicio.isBefore(fin);
	}
}
