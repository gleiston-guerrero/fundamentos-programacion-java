import java.util.Scanner;

// Indica si la oficina está abierta y cuánto falta para el cierre
public class HorarioAtencion {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Día (1 = lunes, 7 = domingo): ");
		int dia = entrada.nextInt();
		System.out.print("Hora y minutos (por ejemplo, 14 30): ");
		int hora = entrada.nextInt();
		int minutos = entrada.nextInt();

		boolean diaValido = dia >= 1 && dia <= 7;
		boolean horaValida = hora >= 0 && hora <= 23
				&& minutos >= 0 && minutos <= 59;

		if (!diaValido || !horaValida) {
			System.out.println("Datos no válidos.");
		} else {
			int momento = hora * 60 + minutos;  // minutos desde medianoche
			int apertura = switch (dia) {
				case 6 -> 9 * 60;               // sábado, 09:00
				case 7 -> 0;                    // domingo, cerrado
				default -> 8 * 60;              // de lunes a viernes, 08:00
			};
			int cierre = switch (dia) {
				case 6 -> 13 * 60;              // sábado, 13:00
				case 7 -> 0;                    // apertura = cierre: no abre
				default -> 18 * 60;             // de lunes a viernes, 18:00
			};

			// la apertura pertenece al intervalo; el cierre, no
			if (momento >= apertura && momento < cierre) {
				System.out.println("Abierto. Minutos para el cierre: "
						+ (cierre - momento));
			} else {
				System.out.println("Cerrado.");
			}
		}
		entrada.close();
	}
}
