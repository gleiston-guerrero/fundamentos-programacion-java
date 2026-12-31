package duplicados;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class BuscadorTest {
	@TempDir
	Path carpeta;  // JUnit la crea y la borra en cada prueba

	private Path crear(String nombre, String texto) throws IOException {
		Path ruta = carpeta.resolve(nombre);
		Files.createDirectories(ruta.getParent());
		return Files.writeString(ruta, texto);
	}

	@Test
	void agrupaPorContenidoYNoPorNombre() throws Exception {
		Path a = crear("a.txt", "hola");
		Path b = crear("copias/b.txt", "hola");
		crear("c.txt", "aloh");  // mismo tamaño, otro contenido
		crear("d.txt", "distinto");
		List<Grupo> grupos = Buscador.buscar(carpeta, p -> { });
		assertEquals(1, grupos.size());
		assertEquals(Set.of(a, b), Set.copyOf(grupos.get(0).rutas()));
		assertEquals(4, grupos.get(0).recuperables());
	}

	@Test
	void laCarpetaVaciaNoTieneDuplicados() throws Exception {
		assertTrue(Buscador.buscar(carpeta, p -> { }).isEmpty());
	}

	@Test
	void seDetieneSiInterrumpenElHilo() throws Exception {
		crear("a.txt", "hola");
		crear("b.txt", "hola");
		Thread.currentThread().interrupt();
		assertThrows(InterruptedException.class,
				() -> Buscador.buscar(carpeta, p -> { }));
	}
}
