import java.util.ArrayList;
import java.util.List;
// Archivo: GestionCurso.java (nombre de su única clase public)
class Estudiante {
	private String nombre;
	private double nota;
	
	public Estudiante(String nombre, double nota) {
		this.nombre = nombre;
		this.nota = nota;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public double getNota() {
		return nota;
	}
	
	public boolean aprobo() {
		return nota >= 7.0;
	}
}

class Curso {
	private String nombreCurso;
	private List<Estudiante> estudiantes;
	
	public Curso(String nombreCurso) {
		this.nombreCurso = nombreCurso;
		this.estudiantes = new ArrayList<>();  // lista que crece
	}
	
	public void agregarEstudiante(Estudiante estudiante) {
		estudiantes.add(estudiante);
	}
	
	public double calcularPromedio() {
		double suma = 0.0;
		for (Estudiante e : estudiantes) {
			suma += e.getNota();
		}
		return estudiantes.isEmpty() ? 0.0 : suma / estudiantes.size();
	}
	
	public double calcularMaxima() {
		double maxima = Double.NEGATIVE_INFINITY;
		for (Estudiante e : estudiantes) {
			if (e.getNota() > maxima) {
				maxima = e.getNota();
			}
		}
		return maxima;
	}
	
	public double calcularMinima() {
		double minima = Double.POSITIVE_INFINITY;
		for (Estudiante e : estudiantes) {
			if (e.getNota() < minima) {
				minima = e.getNota();
			}
		}
		return minima;
	}
	
	public int contarAprobados() {
		int contador = 0;
		for (Estudiante e : estudiantes) {
			if (e.aprobo()) {
				contador++;
			}
		}
		return contador;
	}
	
	public void mostrarReporte() {
		System.out.println("=== REPORTE DEL CURSO " + nombreCurso + " ===");
		System.out.println("Promedio: " + calcularPromedio());
		System.out.println("Nota maxima: " + calcularMaxima());
		System.out.println("Nota minima: " + calcularMinima());
		System.out.println("Aprobados: " + contarAprobados());
		
		for (Estudiante e : estudiantes) {
			System.out.println(e.getNombre() + " -> " + e.getNota());
		}
	}
}

public class GestionCurso {
	public static void main(String[] args) {
		Curso curso = new Curso("Programacion");
		
		curso.agregarEstudiante(new Estudiante("Ana", 8.5));
		curso.agregarEstudiante(new Estudiante("Luis", 6.2));
		curso.agregarEstudiante(new Estudiante("Maria", 9.1));
		curso.agregarEstudiante(new Estudiante("Carlos", 5.8));
		curso.agregarEstudiante(new Estudiante("Elena", 7.4));
		
		curso.mostrarReporte();
	}
}
