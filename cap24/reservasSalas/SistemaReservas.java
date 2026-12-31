import java.io.IOException;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class SistemaReservas {
	public static void main(String[] args) throws IOException {
		var servicio = new ServicioReservas(
				new RepositorioArchivo(Path.of("reservas.csv")));
		Scanner entrada = new Scanner(System.in);
		String opcion;
		do {
			opcion = pedir(entrada, "1) Reservar 2) Ver agenda 3) Salir: ");
			try {
				if (opcion.equals("1")) {
					String sala = pedir(entrada, "Sala: ");
					String fecha = pedir(entrada, "Fecha (AAAA-MM-DD): ");
					String inicio = pedir(entrada, "Inicio (HH:MM): ");
					String fin = pedir(entrada, "Fin (HH:MM): ");
					String responsable = pedir(entrada, "Responsable: ");
					// reservar valida y guarda, o lanza una excepción
					servicio.reservar(new Reserva(sala, LocalDate.parse(fecha),
							LocalTime.parse(inicio), LocalTime.parse(fin),
							responsable));
					System.out.println("Reserva registrada.");
				} else if (opcion.equals("2")) {
					String sala = pedir(entrada, "Sala: ");
					LocalDate fecha = LocalDate.parse(
							pedir(entrada, "Fecha (AAAA-MM-DD): "));
					for (Reserva r : servicio.agenda(sala, fecha)) {
						System.out.println(r.inicio() + " a " + r.fin()
								+ "  " + r.responsable());
					}
				}
			} catch (DateTimeException e) {
				// parse rechaza fechas como 2027-02-30 y horas como 25:00
				System.out.println("Fecha u hora no válida.");
			} catch (IllegalArgumentException | IllegalStateException
					| IOException e) {
				System.out.println("Sin efecto: " + e.getMessage());
			}
		} while (!opcion.equals("3"));
		entrada.close();
	}

	// Muestra el mensaje y devuelve la respuesta sin espacios en los extremos
	private static String pedir(Scanner entrada, String mensaje) {
		System.out.print(mensaje);
		return entrada.nextLine().trim();
	}
}
