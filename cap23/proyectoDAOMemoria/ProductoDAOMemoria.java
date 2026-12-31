import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
// Mismo contrato en memoria: prueba la lógica sin base de datos
public class ProductoDAOMemoria implements ProductoDAO {
	private final Map<String, Producto> productos = new TreeMap<>();
	private int ventasRegistradas = 0;
	@Override
	public Producto buscar(String codigo) {
		return productos.get(codigo);
	}
	@Override
	public List<Producto> listar() {
		return new ArrayList<>(productos.values());  // copia los valores
	}
	@Override
	public void insertar(Producto producto) {
		productos.put(producto.getCodigo(), producto);
	}
	@Override
	public void registrarVenta(Producto producto, int cantidad, BigDecimal subtotal) {
		productos.put(producto.getCodigo(), producto);
		ventasRegistradas++;
	}
	public int getVentasRegistradas() {
		return ventasRegistradas;
	}
}
