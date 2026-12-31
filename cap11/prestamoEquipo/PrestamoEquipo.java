import java.util.Scanner;

public class PrestamoEquipo {
	public static void main(String[] args) {
		final int MAXIMO_EQUIPOS = 2;
		Scanner entrada = new Scanner(System.in);

		System.out.print("¿Cuenta activa? (true/false): ");
		boolean cuentaActiva = entrada.nextBoolean();
		System.out.print("Equipos que tiene en su poder: ");
		int equipos = entrada.nextInt();
		System.out.print("¿Tiene deuda? (true/false): ");
		boolean tieneDeuda = entrada.nextBoolean();
		System.out.print("¿Tiene autorización? (true/false): ");
		boolean autorizado = entrada.nextBoolean();

		// Cada condición descarta un caso; al final solo queda el normal
		String respuesta;
		if (!cuentaActiva) {
			respuesta = "Rechazada: la cuenta no está activa.";
		} else if (equipos >= MAXIMO_EQUIPOS) {
			respuesta = "Rechazada: alcanzó el límite de equipos.";
		} else if (tieneDeuda && !autorizado) {
			respuesta = "Rechazada: tiene una deuda pendiente.";
		} else if (tieneDeuda) {
			respuesta = "Aprobada con autorización; recordar la deuda.";
		} else {
			respuesta = "Aprobada.";
		}
		System.out.println(respuesta);
		entrada.close();
	}
}
