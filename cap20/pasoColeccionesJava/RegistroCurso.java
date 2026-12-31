import java.util.ArrayList;
// Archivo: RegistroCurso.java (nombre de su única clase public)
class EstudianteRegistro {
	String nombre;
	double promedio;
	EstudianteRegistro(String nombre, double promedio) {
		this.nombre = nombre;
		this.promedio = promedio;
	}
}
public class RegistroCurso {
	public static void agregarEstudiante(ArrayList<EstudianteRegistro> lista,
	String nombre,
	double promedio) {
		lista.add(new EstudianteRegistro(nombre, promedio));
	}
	
	public static double calcularPromedioGeneral(ArrayList<EstudianteRegistro> lista) {
		double suma = 0.0;
		for (EstudianteRegistro e : lista) {
			suma += e.promedio;
		}
		// Si la lista está vacía, se evita dividir entre cero
		return lista.isEmpty() ? 0.0 : suma / lista.size();
	}
	public static void mostrarEstudiantes(ArrayList<EstudianteRegistro> lista) {
		for (EstudianteRegistro e : lista) {
			System.out.println(e.nombre + " -> " + e.promedio);
		}
	}
	public static void main(String[] args) {
		ArrayList<EstudianteRegistro> estudiantes = new ArrayList<>();
		// <> toma el tipo de elemento declarado a la izquierda
		agregarEstudiante(estudiantes, "Ana", 8.7);
		agregarEstudiante(estudiantes, "Luis", 7.9);
		agregarEstudiante(estudiantes, "Marta", 9.1);
		mostrarEstudiantes(estudiantes);
		System.out.println("Promedio general: " +
		calcularPromedioGeneral(estudiantes));
	}
}
