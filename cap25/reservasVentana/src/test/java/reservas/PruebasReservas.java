package reservas;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PruebasReservas {
	private static final LocalDate DIA = LocalDate.of(2027, 3, 15);
	private static int fallos = 0;

	// Repositorio de prueba: en memoria y con fallas simuladas
	static class RepositorioMemoria implements RepositorioReservas {
		List<Reserva> guardadas = List.of();
		boolean falla = false;
		@Override
		public List<Reserva> cargar() { return guardadas; }
		@Override
		public void guardar(List<Reserva> reservas) throws IOException {
			if (falla) {
				throw new IOException("disco lleno");
			}
			guardadas = List.copyOf(reservas);
		}
	}

	private static void verificar(boolean condicion, String caso) {
		System.out.println((condicion ? "[OK]    " : "[FALLA] ") + caso);
		if (!condicion) {
			fallos++;
		}
	}

	private static boolean acepta(ServicioReservas servicio, String sala,
			String inicio, String fin) {
		try {
			servicio.reservar(new Reserva(sala, DIA,
					LocalTime.parse(inicio), LocalTime.parse(fin), "Ana"));
			return true;
		} catch (IllegalArgumentException | IllegalStateException
				| IOException e) {
			return false;
		}
	}

	public static void main(String[] args) throws IOException {
		RepositorioMemoria memoria = new RepositorioMemoria();
		ServicioReservas s = new ServicioReservas(memoria);
		verificar(acepta(s, "Azul", "09:00", "10:00"), "CP-01 primera");
		verificar(!acepta(s, "Azul", "09:30", "10:30"), "CP-02 parcial");
		verificar(!acepta(s, "Azul", "09:15", "09:45"), "CP-03 contenida");
		verificar(!acepta(s, "Azul", "08:00", "11:00"), "CP-04 contiene");
		verificar(acepta(s, "Azul", "10:00", "11:00"), "CP-05 consecutiva");
		verificar(acepta(s, "Verde", "09:00", "10:00"), "CP-06 otra sala");
		verificar(!acepta(s, "Azul", "12:00", "12:00"), "CP-07 nula");
		memoria.falla = true;
		boolean aceptada = acepta(s, "Azul", "15:00", "16:00");
		int total = s.agenda("Azul", DIA).size();
		verificar(!aceptada && total == 2, "CP-08 fallo al guardar");
		memoria.falla = false;
		ServicioReservas reiniciado = new ServicioReservas(memoria);
		total = reiniciado.agenda("Azul", DIA).size();
		verificar(total == 2, "CP-09 datos conservados");
		System.out.println("Casos fallidos: " + fallos);
	}
}
