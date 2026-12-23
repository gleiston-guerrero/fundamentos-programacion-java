import java.math.BigDecimal;
import java.util.Scanner;

public class TarifaEstacionamiento {
	static final int MINUTOS_GRACIA = 15;
	static final int MINUTOS_DIA = 24 * 60;
	// importes en centavos enteros: sin errores de redondeo
	static final int CENTAVOS_HORA = 150;
	static final int CENTAVOS_TOPE_DIA = 1200;

	static int calcular(int minutos) {
		if (minutos < 0) {
			throw new IllegalArgumentException("Minutos negativos.");
		}
		if (minutos <= MINUTOS_GRACIA) {
			return 0;
		}
		int diasCompletos = minutos / MINUTOS_DIA;
		int resto = minutos % MINUTOS_DIA;
		int horas = (resto + 59) / 60;  // redondeo hacia arriba con enteros
		int cobroResto = Math.min(horas * CENTAVOS_HORA, CENTAVOS_TOPE_DIA);
		return diasCompletos * CENTAVOS_TOPE_DIA + cobroResto;
	}

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Minutos de permanencia: ");
		int minutos = entrada.nextInt();
		BigDecimal valor = BigDecimal.valueOf(calcular(minutos), 2);
		System.out.println("Valor a pagar: " + valor);
		entrada.close();
	}
}
