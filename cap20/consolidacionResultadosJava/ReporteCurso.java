import java.util.ArrayList;
// Archivo: ReporteCurso.java (nombre de su única clase public)
class ResultadoEstudiante {
	String nombre;
	double nota;
	
	ResultadoEstudiante(String nombre, double nota) {
		this.nombre = nombre;
		this.nota = nota;
	}
}

public class ReporteCurso {
	
	public static double promedioGeneral(ArrayList<ResultadoEstudiante> lista) {
		double suma = 0.0;
		for (ResultadoEstudiante e : lista) {
			suma += e.nota;
		}
		return lista.isEmpty() ? 0.0 : suma / lista.size();
	}
	
	public static int contarAprobados(ArrayList<ResultadoEstudiante> lista) {
		int total = 0;
		for (ResultadoEstudiante e : lista) {
			if (e.nota >= 7.0) {
				total++;
			}
		}
		return total;
	}
	
	public static void mostrarReporte(ArrayList<ResultadoEstudiante> lista) {
		System.out.println("=== REPORTE DEL CURSO ===");
		for (ResultadoEstudiante e : lista) {
			System.out.println(e.nombre + " -> " + e.nota);
		}
		System.out.println("Promedio general: " + promedioGeneral(lista));
		System.out.println("Total de aprobados: " + contarAprobados(lista));
	}
	
	public static void main(String[] args) {
		ArrayList<ResultadoEstudiante> curso = new ArrayList<>();
		curso.add(new ResultadoEstudiante("Ana", 8.5));
		curso.add(new ResultadoEstudiante("Luis", 6.8));
		curso.add(new ResultadoEstudiante("Marta", 9.3));
		
		mostrarReporte(curso);
	}
}
