import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrdenCalificaciones {
	record Alumno(String nombre, double nota) { }

	public static void main(String[] args) {
		List<Alumno> curso = new ArrayList<>(List.of(
			new Alumno("Rosa", 8.5), new Alumno("Luis", 9.2),
			new Alumno("Ana", 8.5), new Alumno("Eva", 7.0)));

		curso.sort(Comparator.comparing(Alumno::nombre));
		System.out.println("Por nombre:");
		for (Alumno a : curso) {
			System.out.println("  " + a.nombre() + " " + a.nota());
		}

		// primero la nota más alta; si empatan, por nombre
		curso.sort(Comparator.comparingDouble(Alumno::nota).reversed()
			.thenComparing(Alumno::nombre));
		System.out.println("Por nota:");
		for (Alumno a : curso) {
			System.out.println("  " + a.nombre() + " " + a.nota());
		}
	}
}
