import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.IntStream;

public class PruebasPrestamo {
	private static Connection conectar() throws SQLException {
		return DriverManager.getConnection(
				"jdbc:postgresql://localhost:5432/prestamos",
				System.getenv("PRESTAMOS_USUARIO"),
				System.getenv("PRESTAMOS_CLAVE"));
	}

	private static boolean intentar(int persona) {
		try (Connection conexion = conectar()) {
			PrestamoDAO dao = new PrestamoDAO(conexion);
			return dao.prestar("E02", "Persona " + persona);
		} catch (SQLException e) {
			throw new IllegalStateException(e);
		}
	}

	private static void mostrar(String accion, boolean resultado) {
		System.out.println(accion + ": " + resultado);
	}

	public static void main(String[] args) throws SQLException {
		try (Connection conexion = conectar()) {
			PrestamoDAO dao = new PrestamoDAO(conexion);
			mostrar("Prestar E01", dao.prestar("E01", "Ana O'Brien"));
			mostrar("Prestar E01 otra vez", dao.prestar("E01", "Luis"));
			mostrar("Prestar X99", dao.prestar("X99", "Luis"));
			mostrar("Devolver E01", dao.devolver("E01"));
			mostrar("Devolver E01 otra vez", dao.devolver("E01"));
			try {
				dao.prestar("E01", "");  // la base lo rechaza
			} catch (SQLException e) {
				System.out.println("Nombre vacío rechazado");
			}
			mostrar("E01 sigue libre", dao.prestar("E01", "Luis"));
		}
		// Veinte personas piden la misma cámara al mismo tiempo
		long concedidos = IntStream.range(0, 20).parallel()
				.filter(PruebasPrestamo::intentar).count();
		System.out.println("Préstamos concedidos de E02: " + concedidos);
	}
}
