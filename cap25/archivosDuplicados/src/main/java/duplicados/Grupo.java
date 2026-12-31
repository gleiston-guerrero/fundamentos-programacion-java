package duplicados;

import java.nio.file.Path;
import java.util.List;

// Archivos con el mismo contenido y, por tanto, del mismo tamaño
public record Grupo(long bytes, List<Path> rutas) {
	public long recuperables() {
		return bytes * (rutas.size() - 1);  // basta conservar uno
	}
}
