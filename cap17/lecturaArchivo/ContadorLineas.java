import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class ContadorLineas {
	static int contarNoVacias(Path archivo) throws IOException {
		int total = 0;
		// el lector se cierra solo al salir del bloque, haya o no una falla
		try (BufferedReader lector = Files.newBufferedReader(archivo)) {
			String linea = lector.readLine();
			while (linea != null) {  // null indica el final del archivo
				if (!linea.isBlank()) {
					total++;
				}
				linea = lector.readLine();
			}
		}
		return total;
	}

	public static void main(String[] args) {
		Path archivo = Path.of("notas.txt");
		try {
			System.out.println("Líneas con datos: " + contarNoVacias(archivo));
		} catch (NoSuchFileException e) {  // la más específica va primero
			System.out.println("No existe el archivo " + e.getFile());
		} catch (IOException e) {
			System.out.println("No se pudo leer el archivo: " + e.getMessage());
		}
	}
}
