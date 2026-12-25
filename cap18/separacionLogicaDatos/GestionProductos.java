class Producto {
	String codigo;
	String nombre;
	double precio;
	// El constructor lleva el nombre de la clase y no declara tipo
	Producto(String codigo, String nombre, double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
	}
}

public class GestionProductos {
	
	public static boolean precioValido(Producto producto) {
		return producto.precio >= 0.0;
	}
	
	public static double calcularPrecioConIVA(Producto producto) {
		return producto.precio * 1.15; // IVA del 15 %
	}
	
	public static void mostrarProducto(Producto producto) {
		System.out.println("Código: " + producto.codigo);
		System.out.println("Nombre: " + producto.nombre);
		System.out.println("Precio base: " + producto.precio);
		System.out.println("Precio con IVA: " + calcularPrecioConIVA(producto));
	}
	
	public static void main(String[] args) {
		Producto p = new Producto("P001", "Teclado", 25.0);
		
		if (precioValido(p)) {
			mostrarProducto(p);
		} else {
			System.out.println("El producto contiene un precio inválido.");
		}
	}
}
