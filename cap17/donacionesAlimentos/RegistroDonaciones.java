import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class RegistroDonaciones {
	static ResumenDonaciones procesar(List<String> lineas) {
		Map<String, Integer> kilos = new TreeMap<>();
		Set<String> donantes = new TreeSet<>();
		List<Donacion> validas = new ArrayList<>();
		List<String> rechazadas = new ArrayList<>();

		for (int i = 0; i < lineas.size(); i++) {
			try {
				Donacion d = Donacion.desdeLinea(lineas.get(i));
				validas.add(d);
				donantes.add(d.donante());
				kilos.merge(d.producto(), d.kilos(), Integer::sum);
			} catch (IllegalArgumentException | DateTimeParseException e) {
				// una línea dañada no detiene el proceso, pero queda anotada
				// se escribe i + 1 porque las personas cuentan desde uno
				rechazadas.add("Línea " + (i + 1) + ": " + e.getMessage());
			}
		}
		return new ResumenDonaciones(kilos, donantes, validas, rechazadas);
	}

	public static void main(String[] args) {
		Path archivo = Path.of("donaciones.txt");
		try {
			procesar(Files.readAllLines(archivo)).mostrar();
		} catch (IOException e) {
			System.out.println("No se pudo leer el archivo: " + e.getMessage());
		}
	}
}
