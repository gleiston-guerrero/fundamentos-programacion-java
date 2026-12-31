import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class ProcesarCalificacionesPostgreSQL {
	public static void main(String[] args) {
		// Las credenciales se leen de variables de entorno, no del código
		String url = "jdbc:postgresql://localhost:5432/academico";
		String usuario = System.getenv("DB_USUARIO");
		String clave = System.getenv("DB_CLAVE");
		
		String sql = """
		SELECT id, nombre, notaUno, notaDos, notaTres
		FROM calificaciones
		ORDER BY id
		""";  // bloque de texto: una cadena de varias líneas
		double sumaPromedios = 0;
		int cantidad = 0;
		
		try (  // los recursos se cierran solos al terminar
		Connection conexion = DriverManager.getConnection(url, usuario, clave);
		Statement sentencia = conexion.createStatement();
		ResultSet rs = sentencia.executeQuery(sql)
		) {
			System.out.println("REPORTE DE CALIFICACIONES DESDE POSTGRESQL");
			System.out.println("------------------------------------------");
			while (rs.next()) {  // false cuando no quedan filas
				int id = rs.getInt("id");
				String nombre = rs.getString("nombre");
				double notaUno = rs.getDouble("notaUno");
				double notaDos = rs.getDouble("notaDos");
				double notaTres = rs.getDouble("notaTres");
				double promedio = (notaUno + notaDos + notaTres) / 3.0;
				String estado = promedio >= 7.0 ? "Aprobado" : "Reprobado";
				
				sumaPromedios += promedio;
				cantidad++;  // suma 1 al contador
				System.out.printf(
				"ID: %d | Nombre: %s | Promedio: %.2f | Estado: %s%n",
				id, nombre, promedio, estado
				);
			}
			
			if (cantidad > 0) {  // evita dividir entre cero
				double promedioGeneral = sumaPromedios / cantidad;
				System.out.println("------------------------------------------");
				System.out.printf("Promedio general del curso: %.2f%n", promedioGeneral);
			} else {
				System.out.println("No existen registros en la tabla calificaciones.");
			}
		} catch (Exception e) {
			System.out.println("Error al consultar PostgreSQL: " + e.getMessage());
		}
	}
}
