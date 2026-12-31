import java.util.Set;
import java.util.TreeSet;

public class AsistenciaTalleres {
	public static void main(String[] args) {
		// TreeSet mantiene los nombres en orden alfabético
		Set<String> lunes = new TreeSet<>();
		String[] firmas = {"Rosa", "Iván", "Ana", "Rosa", "Luis"};
		for (String nombre : firmas) {
			if (!lunes.add(nombre)) {  // add devuelve false si ya estaba
				System.out.println("Firma repetida: " + nombre);
			}
		}
		Set<String> martes = new TreeSet<>(Set.of("Ana", "Eva", "Luis"));

		// se trabaja sobre copias porque estas operaciones modifican el conjunto
		Set<String> alguno = new TreeSet<>(lunes);
		alguno.addAll(martes);
		Set<String> ambos = new TreeSet<>(lunes);
		ambos.retainAll(martes);
		Set<String> soloLunes = new TreeSet<>(lunes);
		soloLunes.removeAll(martes);

		System.out.println("Algún día:  " + alguno);
		System.out.println("Los dos:    " + ambos);
		System.out.println("Solo lunes: " + soloLunes);
	}
}
