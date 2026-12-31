import java.sql.Connection;
import java.sql.SQLException;

public class PrestamoDAO {
	private final Connection conexion;

	public PrestamoDAO(Connection conexion) {
		this.conexion = conexion;
	}

	// Devuelve false si el equipo no existe o ya está prestado
	public boolean prestar(String codigo, String persona)
			throws SQLException {
		return enTransaccion(
				"UPDATE equipo SET disponible = FALSE"
						+ " WHERE codigo = ? AND disponible",
				"INSERT INTO prestamo (codigo, persona) VALUES (?, ?)",
				codigo, persona);
	}

	// Devuelve false si el equipo no estaba prestado
	public boolean devolver(String codigo) throws SQLException {
		return enTransaccion(
				"UPDATE equipo SET disponible = TRUE"
						+ " WHERE codigo = ? AND NOT disponible",
				"UPDATE prestamo SET devuelto = CURRENT_DATE"
						+ " WHERE codigo = ? AND devuelto IS NULL",
				codigo);
	}

	// Ejecuta las dos sentencias juntas, o ninguna
	private boolean enTransaccion(String cambio, String registro,
			String... datos) throws SQLException {
		conexion.setAutoCommit(false);
		try (var primera = conexion.prepareStatement(cambio);
				var segunda = conexion.prepareStatement(registro)) {
			primera.setString(1, datos[0]);
			if (primera.executeUpdate() == 0) {  // ninguna fila cumple
				conexion.rollback();
				return false;
			}
			for (int i = 0; i < datos.length; i++) {
				segunda.setString(i + 1, datos[i]);
			}
			segunda.executeUpdate();
			conexion.commit();
			return true;
		} catch (SQLException | RuntimeException e) {
			conexion.rollback();  // ante cualquier falla
			throw e;
		} finally {
			conexion.setAutoCommit(true);
		}
	}
}
