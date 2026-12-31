import java.util.ArrayList;
import java.util.List;

public class ListaNotas {
	static double promedio(List<Double> notas) {
		if (notas.isEmpty()) {
			throw new IllegalArgumentException("La lista de notas está vacía.");
		}
		double suma = 0;
		for (double nota : notas) {  // cada Double se convierte en double
			suma += nota;
		}
		return suma / notas.size();
	}

	public static void main(String[] args) {
		List<Double> notas = new ArrayList<>();
		notas.add(8.5);
		notas.add(6.0);
		notas.add(9.2);
		notas.add(1, 7.0);  // inserta en la posición 1 y desplaza el resto
		System.out.println(notas + " tiene " + notas.size() + " elementos");

		notas.set(2, 6.5);  // reemplaza el 6.0
		notas.remove(0);  // con un int, elimina por posición
		System.out.println(notas + " contiene 9.2: " + notas.contains(9.2));
		System.out.printf("Promedio: %.2f%n", promedio(notas));
	}
}
