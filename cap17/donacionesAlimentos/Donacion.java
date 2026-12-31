import java.time.LocalDate;

public record Donacion(String donante, String producto,
		int kilos, LocalDate caducidad) {
	public Donacion {  // comprueba los datos antes de crear el objeto
		if (donante.isBlank() || producto.isBlank()) {
			throw new IllegalArgumentException("falta el donante o el producto");
		}
		if (kilos <= 0) {
			throw new IllegalArgumentException("kilos no positivos: " + kilos);
		}
	}

	/** Convierte una línea «donante;producto;kilos;caducidad». */
	public static Donacion desdeLinea(String linea) {
		String[] partes = linea.split(";");
		if (partes.length != 4) {
			throw new IllegalArgumentException(
				"hay " + partes.length + " datos y se esperaban 4");
		}
		return new Donacion(partes[0].trim(), partes[1].trim().toLowerCase(),
			Integer.parseInt(partes[2].trim()),
			LocalDate.parse(partes[3].trim()));
	}
}
