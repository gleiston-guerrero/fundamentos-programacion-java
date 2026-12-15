import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EventoCalificacionRepository {
	private final JdbcTemplate jdbcTemplate;
	public EventoCalificacionRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<EventoCalificacion> obtenerEventos() {
		String sql = """
		SELECT id, nombre, notaUno, notaDos, notaTres
		FROM calificaciones ORDER BY id
		""";
		return jdbcTemplate.query(sql, (rs, rowNum) -> new EventoCalificacion(
		"EVT-CAL-" + rs.getInt("id"),
		rs.getInt("id"),
		rs.getString("nombre"),
		rs.getDouble("notaUno"),
		rs.getDouble("notaDos"),
		rs.getDouble("notaTres")
		));
	}
}
