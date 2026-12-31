import java.math.BigDecimal;
class Producto {
	String codigo;
	String nombre;
	BigDecimal precio;
	// El constructor lleva el nombre de la clase y no declara tipo
	Producto(String codigo, String nombre, BigDecimal precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
	}
}
// Archivo: GestionProductos.java (nombre de su única clase public)
public class GestionProductos {
	
	public static boolean precioValido(Producto producto) {
		return producto.precio.signum() >= 0;
	}
	
	public static BigDecimal calcularPrecioConIVA(Producto producto) {
		return producto.precio.multiply(new BigDecimal("1.15")); // IVA del 15 %
	}
	
	public static void mostrarProducto(Producto producto) {
		System.out.println("Código: " + producto.codigo);
		System.out.println("Nombre: " + producto.nombre);
		System.out.println("Precio base: " + producto.precio);
		System.out.println("Precio con IVA: " + calcularPrecioConIVA(producto));
	}
	
	public static void main(String[] args) {
		Producto p = new Producto("P001", "Teclado", new BigDecimal("25.00"));
		if (precioValido(p)) {
			mostrarProducto(p);
		} else {
			System.out.println("El producto contiene un precio inválido.");
		}
	}
}
