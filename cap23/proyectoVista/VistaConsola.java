import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

// Vista: única clase que lee del teclado y escribe en pantalla
public class VistaConsola {
	private final Scanner entrada;

	public VistaConsola(Scanner entrada) {
		this.entrada = entrada;
	}

	public int leerOpcion() {
		System.out.println("1. Registrar  2. Listar  3. Vender  4. Existencias bajas  0. Salir");
		return leerEntero("Opción: ");
	}

	public String leerTexto(String mensaje) {
		System.out.print(mensaje);
		return entrada.nextLine().trim();
	}

	public int leerEntero(String mensaje) {
		// Repite la pregunta hasta recibir un entero válido; return sale del ciclo
		while (true) {
			try {
				return Integer.parseInt(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Ingrese un número entero.");
			}
		}
	}

	public BigDecimal leerImporte(String mensaje) {
		while (true) {
			try {
				return new BigDecimal(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Ingrese un importe con punto decimal, por ejemplo 2.50.");
			}
		}
	}

	public void mostrarProductos(List<Producto> productos) {
		for (Producto p : productos) {
			System.out.printf("%-8s %-24s %10.2f %6d%n", p.getCodigo(),
					p.getNombre(), p.getPrecio(), p.getExistencias());
		}
	}

	// Toda la salida pasa por este método: pasar de la consola a otra
	// interfaz solo exige modificar la vista, no el controlador ni el modelo
	public void mostrarMensaje(String mensaje) {
		System.out.println(mensaje);
	}
}
