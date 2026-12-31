import java.util.ArrayList;
// Archivo: ConsultaEstudiantes.java (nombre de su única clase public)
class EstudianteApp {
	String cedula;
	String nombre;
	EstudianteApp(String cedula, String nombre) {
		this.cedula = cedula;
		this.nombre = nombre;
	}
}
public class ConsultaEstudiantes {
	
	public static void registrar(ArrayList<EstudianteApp> lista,
	String cedula,
	String nombre) {
		lista.add(new EstudianteApp(cedula, nombre));
	}
	
	public static EstudianteApp buscarPorCedula(ArrayList<EstudianteApp> lista,
	String cedula) {
		for (EstudianteApp e : lista) {
			if (e.cedula.equals(cedula)) {
				return e;
			}
		}
		return null;   // null: no se encontró; quien invoca el método debe comprobarlo antes de usar el resultado
	}
	
	public static void main(String[] args) {
		ArrayList<EstudianteApp> estudiantes = new ArrayList<>();
		registrar(estudiantes, "0101", "Mónica");
		registrar(estudiantes, "0102", "David");
		EstudianteApp encontrado = buscarPorCedula(estudiantes, "0102");
		
		if (encontrado != null) {
			System.out.println("Estudiante encontrado: " + encontrado.nombre);
		} else {
			System.out.println("No existe un estudiante con esa cédula.");
		}
	}
}
