import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;
// Archivo: ProcesarCalificacionesJson.java (nombre de su única clase public)
class Estudiante {
	int Id;
	String Nombre;
	double Nota1;
	double Nota2;
	double Nota3;
	
	double calcularPromedio() {
		return (Nota1 + Nota2 + Nota3) / 3.0;
	}
	
	String obtenerEstado() {
		return calcularPromedio() >= 7.0 ? "Aprobado" : "Reprobado";
	}
}

public class ProcesarCalificacionesJson {
	public static void main(String[] args) {
		String archivoJson = "calificaciones.json";
		try (Reader reader = new FileReader(archivoJson)) {
			Gson gson = new Gson();
			Type tipoLista = new TypeToken<List<Estudiante>>() {}.getType();
			List<Estudiante> estudiantes = gson.fromJson(reader, tipoLista);
			System.out.println("REPORTE DE CALIFICACIONES");
			System.out.println("------------------------");
			double sumaPromedios = 0;
			for (Estudiante e : estudiantes) {  // e toma cada elemento
				double promedio = e.calcularPromedio();
				sumaPromedios += promedio;
				System.out.printf(  // %d entero, %s texto, %.2f 2 decimales
				"ID: %d | Nombre: %s | Promedio: %.2f | Estado: %s%n",
				e.Id, e.Nombre, promedio, e.obtenerEstado()
				);
			}
			double promedioGeneral = sumaPromedios / estudiantes.size();
			System.out.println("------------------------");
			System.out.printf("Promedio general del curso: %.2f%n", promedioGeneral);
		} catch (Exception e) {  // cualquier error de lectura o formato
			System.out.println("Error al procesar el archivo JSON: " + e.getMessage());
		}
	}
}
