package reservas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioArchivo implements RepositorioReservas {
	private final Path archivo;

	public RepositorioArchivo(Path archivo) {
		this.archivo = archivo.toAbsolutePath();
	}

	@Override
	public List<Reserva> cargar() throws IOException {
		List<Reserva> reservas = new ArrayList<>();
		if (Files.exists(archivo)) {  // la primera vez no hay archivo
			for (String linea : Files.readAllLines(archivo)) {
				String[] c = linea.split(";", -1);
				if (c.length != 5) {
					throw new IOException("Línea dañada: " + linea);
				}
				reservas.add(new Reserva(c[0], LocalDate.parse(c[1]),
						LocalTime.parse(c[2]), LocalTime.parse(c[3]),
						c[4]));
			}
		}
		return reservas;
	}

	@Override
	public void guardar(List<Reserva> reservas) throws IOException {
		List<String> lineas = new ArrayList<>();
		for (Reserva r : reservas) {
			lineas.add(String.join(";", r.sala(), r.fecha().toString(),
					r.inicio().toString(), r.fin().toString(),
					r.responsable()));
		}
		// Se escribe aparte y se reemplaza al final, por si hay una falla
		Path temporal = archivo.resolveSibling("reservas.tmp");
		Files.write(temporal, lineas);
		Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
	}
}
