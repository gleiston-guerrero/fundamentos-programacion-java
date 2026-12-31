package taller;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenDAOH2 implements OrdenDAO {
	private final Connection conexion;

	public OrdenDAOH2(Connection conexion) throws SQLException {
		this.conexion = conexion;
		try (var sentencia = conexion.createStatement()) {
			sentencia.execute("""
					CREATE TABLE IF NOT EXISTS orden (
						numero INTEGER GENERATED ALWAYS AS IDENTITY
							PRIMARY KEY,
						cliente VARCHAR(60) NOT NULL,
						equipo VARCHAR(60) NOT NULL,
						falla VARCHAR(200) NOT NULL,
						recibida DATE NOT NULL,
						estado VARCHAR(15) NOT NULL,
						costo DECIMAL(10, 2) CHECK (costo >= 0)
					)""");
		}
	}

	@Override
	public List<Orden> listar() throws SQLException {
		List<Orden> ordenes = new ArrayList<>();
		try (var sentencia = conexion.createStatement();
				var filas = sentencia.executeQuery(
						"SELECT * FROM orden ORDER BY numero DESC")) {
			while (filas.next()) {
				ordenes.add(new Orden(filas.getInt("numero"),
						filas.getString("cliente"),
						filas.getString("equipo"), filas.getString("falla"),
						filas.getObject("recibida", LocalDate.class),
						Estado.valueOf(filas.getString("estado")),
						filas.getBigDecimal("costo")));
			}
		}
		return ordenes;
	}

	@Override
	public void insertar(String cliente, String equipo, String falla,
			LocalDate recibida) throws SQLException {
		try (var sentencia = conexion.prepareStatement("INSERT INTO orden"
				+ " (cliente, equipo, falla, recibida, estado)"
				+ " VALUES (?, ?, ?, ?, 'RECIBIDA')")) {
			sentencia.setString(1, cliente);
			sentencia.setString(2, equipo);
			sentencia.setString(3, falla);
			sentencia.setObject(4, recibida);
			sentencia.executeUpdate();
		}
	}

	@Override
	public void actualizar(Orden orden) throws SQLException {
		try (var sentencia = conexion.prepareStatement(
				"UPDATE orden SET estado = ?, costo = ? WHERE numero = ?")) {
			sentencia.setString(1, orden.estado().name());
			sentencia.setBigDecimal(2, orden.costo());
			sentencia.setInt(3, orden.numero());
			sentencia.executeUpdate();
		}
	}
}
