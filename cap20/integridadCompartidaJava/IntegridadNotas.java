import java.util.ArrayList;
// Archivo: IntegridadNotas.java (nombre de su única clase public)
record NotaCurso(String estudiante, double nota) {}
// el record crea los atributos finales y sus métodos de acceso
public class IntegridadNotas {
	
	// Regla única de integridad para todas las notas
	public static boolean notaValida(double nota) {
		return nota >= 0.0 && nota <= 10.0;
	}
	
	public static void agregarNota(ArrayList<NotaCurso> lista, String estudiante, double nota) {
		if (notaValida(nota)) {
			lista.add(new NotaCurso(estudiante, nota));
		} else {
			System.out.println("Nota de " + estudiante + " fuera de rango: " + nota);
		}
	}
	public static void main(String[] args) {
		ArrayList<NotaCurso> notas = new ArrayList<>();
		agregarNota(notas, "Luis", 8.5);
		agregarNota(notas, "Carla", 12.0);  // se rechaza
		for (NotaCurso registro : notas) {
			System.out.println(registro.estudiante() + ": " + registro.nota());
		}
	}
}
