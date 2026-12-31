import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
public class EdadExacta {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Entrada didáctica: año, mes, día.
		System.out.print("Ingrese año de nacimiento (YYYY): ");
		int anio = sc.nextInt();
		System.out.print("Ingrese mes de nacimiento (1-12): ");
		int mes = sc.nextInt();
		System.out.print("Ingrese día de nacimiento (1-31): ");
		int dia = sc.nextInt();
		LocalDate nacimiento;
		try {
			nacimiento = LocalDate.of(anio, mes, dia);
		} catch (Exception ex) {
			System.out.println("Fecha inválida. Verifique año/mes/día.");
			sc.close();
			return;
		}
		LocalDate hoy = LocalDate.now();
		// Refuerzo de robustez: consistencia temporal (nacimiento no posterior a hoy).
		if (nacimiento.isAfter(hoy)) {
			System.out.println("La fecha de nacimiento no puede ser posterior a la fecha actual.");
			sc.close();
			return;
		}
		Period edad = Period.between(nacimiento, hoy);
		System.out.println("Edad exacta:");
		System.out.println("Años : " + edad.getYears());
		System.out.println("Meses: " + edad.getMonths());
		System.out.println("Días : " + edad.getDays());
		sc.close();
	}
}
