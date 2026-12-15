/*
 * Calcula la edad exacta (años, meses y días) de una persona a partir
 * de su fecha de nacimiento y de la fecha actual del sistema.
 * Supuestos de esta versión:
 *   - Las fechas ingresadas son válidas; no se verifica, por ejemplo,
 *     que el 31 de abril no existe.
 *   - Al "pedir prestado" un mes se suman 30 días, lo que es una
 *     aproximación: los meses reales tienen entre 28 y 31 días.
 * La versión basada en LocalDate y Period, presentada más adelante,
 * elimina ambas limitaciones.
 */
import java.util.Scanner;
import java.time.LocalDate;

public class EdadExacta {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int diaNacimiento;
		int mesNacimiento;
		int anioNacimiento;
		int diaActual;
		int mesActual;
		int anioActual;
		
		int dias;
		int meses;
		int anios;
		
		System.out.print("Ingrese el dia de nacimiento: ");
		diaNacimiento = entrada.nextInt();
		System.out.print("Ingrese el mes de nacimiento: ");
		mesNacimiento = entrada.nextInt();
		
		System.out.print("Ingrese el año de nacimiento: ");
		anioNacimiento = entrada.nextInt();
		
		// Obtener la fecha actual del sistema
		LocalDate fechaActual = LocalDate.now();
		// Extraer día, mes y año
		diaActual = fechaActual.getDayOfMonth();
		mesActual = fechaActual.getMonthValue();
		anioActual = fechaActual.getYear();
		
		// La fecha de nacimiento no puede ser posterior a la fecha actual
		if (anioNacimiento > anioActual
				|| (anioNacimiento == anioActual && mesNacimiento > mesActual)
				|| (anioNacimiento == anioActual && mesNacimiento == mesActual
					&& diaNacimiento > diaActual)) {
			System.out.println("La fecha de nacimiento es incorrecta.");
		} else {
			if (mesNacimiento > mesActual) {
				anios = anioActual - anioNacimiento - 1;
				meses = mesActual + 12 - mesNacimiento;
			} else {
				anios = anioActual - anioNacimiento;
				meses = mesActual - mesNacimiento;
			}
			
			// Día aún no alcanzado: se toma prestado un mes de 30 días
			if (diaNacimiento > diaActual) {
				meses = meses - 1;
				dias = diaActual + 30 - diaNacimiento;
			} else {
				dias = diaActual - diaNacimiento;
			}
			
			System.out.println("Edad exacta:");
			System.out.println("Anios: " + anios);
			System.out.println("Meses: " + meses);
			System.out.println("Días: " + dias);
		}
		entrada.close();
	}
}
