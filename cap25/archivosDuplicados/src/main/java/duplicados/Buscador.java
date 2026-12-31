package duplicados;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.function.IntConsumer;
import java.util.stream.Stream;

public class Buscador {
	// Avisa del avance, de 0 a 100, y se detiene si interrumpen el hilo
	public static List<Grupo> buscar(Path carpeta, IntConsumer avance)
			throws IOException, InterruptedException {
		Map<Long, List<Path>> porTamanio = new HashMap<>();
		try (Stream<Path> rutas = Files.walk(carpeta)) {
			for (Path ruta : (Iterable<Path>) rutas::iterator) {
				if (Files.isRegularFile(ruta)) {
					porTamanio.computeIfAbsent(Files.size(ruta),
							t -> new ArrayList<>()).add(ruta);
				}
			}
		}
		// Un tamaño único no puede tener copias: no hace falta leerlo
		List<Path> candidatos = porTamanio.values().stream()
				.filter(g -> g.size() > 1).flatMap(List::stream).toList();
		Map<String, List<Path>> porHuella = new HashMap<>();
		for (int i = 0; i < candidatos.size(); i++) {
			if (Thread.interrupted()) {
				throw new InterruptedException();
			}
			Path ruta = candidatos.get(i);
			porHuella.computeIfAbsent(huella(ruta),
					h -> new ArrayList<>()).add(ruta);
			avance.accept((i + 1) * 100 / candidatos.size());
		}
		List<Grupo> grupos = new ArrayList<>();
		for (List<Path> rutas : porHuella.values()) {
			if (rutas.size() > 1) {
				grupos.add(new Grupo(Files.size(rutas.get(0)), rutas));
			}
		}
		grupos.sort(Comparator.comparing(Grupo::recuperables).reversed());
		return grupos;
	}

	private static String huella(Path ruta) throws IOException {
		try {
			MessageDigest sha = MessageDigest.getInstance("SHA-256");
			try (InputStream entrada = new DigestInputStream(
					Files.newInputStream(ruta), sha)) {
				entrada.transferTo(OutputStream.nullOutputStream());
			}
			return HexFormat.of().formatHex(sha.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException(e);  // SHA-256 siempre existe
		}
	}
}
