import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class FrecuenciaPalabras {
	record Conteo(String palabra, int veces) {}

	static Map<String, Integer> contar(String texto) {
		Map<String, Integer> conteo = new HashMap<>();
		// Locale.ROOT: igual resultado en cualquier idioma del equipo
		String minusculas = texto.toLowerCase(Locale.ROOT);
		// \\P{L}+ separa por todo lo que no sea una letra, con o sin tilde
		for (String palabra : minusculas.split("\\P{L}+")) {
			if (!palabra.isEmpty()) {
				conteo.merge(palabra, 1, Integer::sum);  // pone 1 o suma 1
			}
		}
		return conteo;
	}

	static List<Conteo> masFrecuentes(Map<String, Integer> conteo,
			int limite) {
		// el mapa no tiene orden: se copia a una lista para ordenarla
		List<Conteo> lista = new ArrayList<>();
		for (Map.Entry<String, Integer> par : conteo.entrySet()) {
			lista.add(new Conteo(par.getKey(), par.getValue()));
		}
		lista.sort(Comparator.comparingInt(Conteo::veces).reversed()
				.thenComparing(Conteo::palabra));  // desempate alfabético
		// Math.min evita un error si hay menos palabras que el límite
		return lista.subList(0, Math.min(limite, lista.size()));
	}

	public static void main(String[] args) {
		String comentarios = "El envío llegó tarde. El producto, bien; "
				+ "el envío, muy tarde. ¿Envío gratis? No: ENVÍO caro "
				+ "y producto correcto.";
		for (Conteo c : masFrecuentes(contar(comentarios), 4)) {
			System.out.println(c.palabra() + ": " + c.veces());
		}
	}
}
