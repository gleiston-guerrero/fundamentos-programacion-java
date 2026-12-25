import java.math.BigDecimal;

// Pruebas de las reglas con el DAO en memoria, sin base de datos
public class PruebasServicioVentas {
	private static int fallos = 0;
	private static void verificar(boolean condicion, String caso) {
		System.out.println((condicion ? "[OK]    " : "[FALLA] ") + caso);
		if (!condicion) {
			fallos++;
		}
	}
	public static void main(String[] args) {
		ProductoDAOMemoria dao = new ProductoDAOMemoria();
		ServicioVentas servicio = new ServicioVentas(dao);
		servicio.registrarProducto(new Producto("P01", "Cuaderno", new BigDecimal("2.50"), 10));
		// CP-01: venta válida descuenta existencias y se persiste
		BigDecimal subtotal = servicio.registrarVenta("P01", 4);
		verificar(subtotal.compareTo(new BigDecimal("10.00")) == 0
				&& dao.buscar("P01").getExistencias() == 6
				&& dao.getVentasRegistradas() == 1, "CP-01 venta válida");
		// CP-02: venta que excede las existencias se rechaza
		try {
			servicio.registrarVenta("P01", 7);
			verificar(false, "CP-02 rechazada");
		} catch (IllegalStateException e) {
			verificar(dao.buscar("P01").getExistencias() == 6
				&& dao.getVentasRegistradas() == 1, "CP-02 rechazada");
		}
		// CP-03: producto inexistente
		try {
			servicio.registrarVenta("X99", 1);
			verificar(false, "CP-03 producto inexistente");
		} catch (IllegalArgumentException e) {
			verificar(true, "CP-03 producto inexistente");
		}
		// CP-04: cantidad cero o negativa
		try {
			servicio.registrarVenta("P01", 0);
			verificar(false, "CP-04 cantidad no positiva");
		} catch (IllegalStateException e) {
			verificar(true, "CP-04 cantidad no positiva");
		}
		// CP-05: código duplicado
		try {
			servicio.registrarProducto(new Producto("P01", "Otro", new BigDecimal("1.00"), 1));
			verificar(false, "CP-05 código duplicado");
		} catch (IllegalArgumentException e) {
			verificar(true, "CP-05 código duplicado");
		}
		// CP-06: existencias bajas (P01 tiene 6 unidades; P02, 50)
		servicio.registrarProducto(new Producto("P02", "Lápiz", new BigDecimal("0.40"), 50));
		var bajas = servicio.listarExistenciasBajas(10);
		verificar(bajas.size() == 1 && bajas.get(0).getCodigo().equals("P01"),
				"CP-06 existencias bajas");
		// cero fallos indica que el servicio cumple todas las reglas probadas
		System.out.println("Casos fallidos: " + fallos);
	}
}
