import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOPostgres implements ProductoDAO {
	private final Connection conexion;

	public ProductoDAOPostgres(Connection conexion) {
		this.conexion = conexion;
	}

	@Override
	public Producto buscar(String codigo) {
		String sql = "SELECT codigo, nombre, precio, existencias FROM producto WHERE codigo = ?";
		// Cada ? se reemplaza con setXxx: el valor viaja aparte de la sentencia, lo que evita la inyección SQL
		try (PreparedStatement ps = conexion.prepareStatement(sql)) {
			ps.setString(1, codigo);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? crearProducto(rs) : null;
			}
		} catch (SQLException e) {
			throw new IllegalStateException("Error al buscar el producto: " + e.getMessage(), e);
		}
	}

	@Override
	public List<Producto> listar() {
		String sql = "SELECT codigo, nombre, precio, existencias FROM producto ORDER BY codigo";
		List<Producto> productos = new ArrayList<>();
		// try con recursos cierra ps y rs al salir, aunque ocurra una excepción
		try (PreparedStatement ps = conexion.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				productos.add(crearProducto(rs));
			}
			return productos;
		} catch (SQLException e) {
			throw new IllegalStateException("Error al listar los productos: " + e.getMessage(), e);
		}
	}

	@Override
	public void insertar(Producto p) {
		String sql = "INSERT INTO producto (codigo, nombre, precio, existencias) VALUES (?, ?, ?, ?)";
		try (PreparedStatement ps = conexion.prepareStatement(sql)) {
			ps.setString(1, p.getCodigo());
			ps.setString(2, p.getNombre());
			ps.setBigDecimal(3, p.getPrecio());
			ps.setInt(4, p.getExistencias());
			ps.executeUpdate();   // INSERT: no devuelve filas
		} catch (SQLException e) {
			throw new IllegalStateException("Error al registrar el producto: " + e.getMessage(), e);
		}
	}

	// Descuenta existencias y registra la venta en una sola transacción: se guardan ambas o ninguna
	@Override
	public void registrarVenta(Producto p, int cantidad, BigDecimal subtotal) {
		String actualizar = "UPDATE producto SET existencias = existencias - ? "
				+ "WHERE codigo = ? AND existencias >= ?";
		String insertar = "INSERT INTO venta (codigo, cantidad, subtotal) VALUES (?, ?, ?)";
		try {
			conexion.setAutoCommit(false);  // inicia la transacción
			try (PreparedStatement ps1 = conexion.prepareStatement(actualizar);
					PreparedStatement ps2 = conexion.prepareStatement(insertar)) {
				ps1.setInt(1, cantidad);
				ps1.setString(2, p.getCodigo());
				ps1.setInt(3, cantidad);
				// Si no hay existencias suficientes, el WHERE no coincide y se modifican 0 filas
				if (ps1.executeUpdate() != 1) {  // filas modificadas
					throw new SQLException("existencias insuficientes en la base de datos");
				}
				ps2.setString(1, p.getCodigo());
				ps2.setInt(2, cantidad);
				ps2.setBigDecimal(3, subtotal);
				ps2.executeUpdate();
				conexion.commit();
			} catch (SQLException | RuntimeException e) {
				conexion.rollback();   // ante cualquier falla
				throw e;   // relanza al catch externo
			} finally {   // se ejecuta siempre
				conexion.setAutoCommit(true);
			}
		} catch (SQLException e) {
			throw new IllegalStateException("Venta no registrada: " + e.getMessage(), e);
		}
	}

	// Convierte la fila actual del ResultSet en un objeto Producto
	private Producto crearProducto(ResultSet rs) throws SQLException {
		return new Producto(rs.getString("codigo"), rs.getString("nombre"),
				rs.getBigDecimal("precio"), rs.getInt("existencias"));
	}
}
