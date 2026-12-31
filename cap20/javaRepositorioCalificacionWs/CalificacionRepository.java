package calificaciones;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository  // Spring crea y registra este objeto
public class CalificacionRepository {
	private final JdbcTemplate jdbcTemplate;  // final: no se reasigna
	// Spring entrega al constructor el JdbcTemplate ya configurado
	public CalificacionRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public List<Calificacion> obtenerTodas() {
		String sql = """
		SELECT id, nombre, notaUno, notaDos, notaTres
		FROM calificaciones
		ORDER BY id
		""";
		return jdbcTemplate.query(sql, (rs, rowNum) -> new Calificacion(
		rs.getInt("id"),
		rs.getString("nombre"),
		rs.getDouble("notaUno"),
		rs.getDouble("notaDos"),
		rs.getDouble("notaTres")
		));
	}
}
