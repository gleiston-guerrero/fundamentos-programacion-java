import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class GuardadoProductos {
	public static void guardarProducto(String codigo, String nombre, double precio)
	throws IOException {  // el error pasa a quien llama
		// true: abre el archivo en modo de anexión
		try (PrintWriter salida = new PrintWriter(new FileWriter("productos.txt", true))) {
			salida.println(codigo + ";" + nombre + ";" + precio);
		}
	}
	public static void main(String[] args) {
		try {
			guardarProducto("P001", "Mouse", 18.50);
			guardarProducto("P002", "Monitor", 145.00);
			System.out.println("Productos guardados correctamente.");
		} catch (IOException e) {
			System.out.println("Error al guardar la información: " + e.getMessage());
		}
	}
}
