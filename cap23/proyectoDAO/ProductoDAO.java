import java.math.BigDecimal;
import java.util.List;

// Contrato de acceso a datos: el resto del sistema no sabe dónde se guardan los productos
public interface ProductoDAO {
	Producto buscar(String codigo);   // sin cuerpo: lo aporta cada DAO
	List<Producto> listar();
	void insertar(Producto producto);
	void registrarVenta(Producto producto, int cantidad, BigDecimal subtotal);
}
