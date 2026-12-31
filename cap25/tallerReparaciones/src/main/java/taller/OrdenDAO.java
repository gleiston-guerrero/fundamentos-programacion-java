package taller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface OrdenDAO {
	List<Orden> listar() throws SQLException;
	void insertar(String cliente, String equipo, String falla,
			LocalDate recibida) throws SQLException;
	void actualizar(Orden orden) throws SQLException;
}
