import java.math.BigDecimal;

public class Producto {
	private final String codigo;
	private final String nombre;
	private final BigDecimal precio;
	private int existencias;
	public Producto(String codigo, String nombre, BigDecimal precio, int existencias) {
		if (codigo == null || codigo.isBlank()) {  // vacío o solo espacios
			throw new IllegalArgumentException("El código es obligatorio.");
		}
		if (precio.signum() < 0 || existencias < 0) {  // signum: signo del importe
			throw new IllegalArgumentException("Precio y existencias no pueden ser negativos.");
		}
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
		this.existencias = existencias;
	}
	public String getCodigo() { return codigo; }
	public String getNombre() { return nombre; }
	public BigDecimal getPrecio() { return precio; }
	public int getExistencias() { return existencias; }
	// Regla de negocio: solo se vende una cantidad positiva y disponible
	public boolean hayExistencias(int cantidad) {
		return cantidad > 0 && cantidad <= existencias;
	}
	public void descontar(int cantidad) {
		if (!hayExistencias(cantidad)) {
			throw new IllegalStateException("Existencias insuficientes para " + codigo + ".");
		}
		existencias -= cantidad;
	}
}
