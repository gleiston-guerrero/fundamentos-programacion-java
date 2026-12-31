import java.util.ArrayList;
// Archivo: ProcesamientoNotas.java (nombre de su única clase public)
class RegistroNota {
	// Asocia a cada estudiante con su nota final
	String nombre;
	double nota;
	RegistroNota(String nombre, double nota) {
		this.nombre = nombre;
		this.nota = nota;
	}
}

public class ProcesamientoNotas {
	// Devuelve 0.0 cuando la lista está vacía, para evitar dividir entre cero
	public static double promedioGeneral(ArrayList<RegistroNota> lista) {
		double suma = 0.0;
		for (RegistroNota r : lista) {
			suma += r.nota;
		}
		return lista.isEmpty() ? 0.0 : suma / lista.size();
	}
	
	// Cuenta como aprobadas las notas mayores o iguales que 7.0
	public static int contarAprobados(ArrayList<RegistroNota> lista) {
		int contador = 0;
		for (RegistroNota r : lista) {
			if (r.nota >= 7.0) {
				contador++;
			}
		}
		return contador;
	}
	public static void main(String[] args) {
		ArrayList<RegistroNota> registros = new ArrayList<>();
		registros.add(new RegistroNota("Sara", 8.4));
		registros.add(new RegistroNota("Joel", 6.2));
		registros.add(new RegistroNota("Nina", 9.0));
		
		System.out.println("Promedio general: " + promedioGeneral(registros));
		System.out.println("Aprobados: " + contarAprobados(registros));
	}
}
