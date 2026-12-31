import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

public class EliminarReprobados {
	public static void main(String[] args) {
		List<Double> notas = new ArrayList<>(List.of(8.5, 4.0, 5.5, 9.2));
		try {
			for (Double nota : notas) {
				if (nota < 7) {
					notas.remove(nota);  // cambia la lista
				}
			}
		} catch (ConcurrentModificationException e) {
			// se captura solo para mostrar el efecto; el arreglo es removeIf
			System.out.println("Recorrido interrumpido: " + notas);
		}

		notas = new ArrayList<>(List.of(8.5, 4.0, 5.5, 9.2));
		notas.removeIf(nota -> nota < 7);
		System.out.println("Con removeIf: " + notas);
	}
}
