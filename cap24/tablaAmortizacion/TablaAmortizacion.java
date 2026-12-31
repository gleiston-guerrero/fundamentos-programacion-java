import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class TablaAmortizacion {
	static final MathContext MC = MathContext.DECIMAL64;  // 16 cifras

	static BigDecimal centavos(BigDecimal valor) {
		return valor.setScale(2, RoundingMode.HALF_UP);
	}

	static BigDecimal cuotaFija(BigDecimal capital, BigDecimal tasa,
			int meses) {
		if (tasa.signum() == 0) {  // evita dividir entre cero
			return centavos(capital.divide(BigDecimal.valueOf(meses), MC));
		}
		// cuota = capital * tasa * (1 + tasa)^meses / ((1 + tasa)^meses - 1)
		BigDecimal potencia = BigDecimal.ONE.add(tasa).pow(meses, MC);
		BigDecimal numerador = capital.multiply(tasa).multiply(potencia);
		BigDecimal denominador = potencia.subtract(BigDecimal.ONE);
		return centavos(numerador.divide(denominador, MC));
	}

	static void mostrarTabla(BigDecimal capital, BigDecimal tasa,
			int meses) {
		if (capital.signum() <= 0 || tasa.signum() < 0 || meses <= 0) {
			throw new IllegalArgumentException("Datos no válidos.");
		}
		BigDecimal cuota = cuotaFija(capital, tasa, meses);
		BigDecimal saldo = centavos(capital);
		BigDecimal totalInteres = BigDecimal.ZERO;
		// %10s reserva diez caracteres y alinea cada valor a la derecha
		System.out.printf("%4s %10s %10s %10s %10s%n",
				"Mes", "Cuota", "Interés", "Capital", "Saldo");
		for (int mes = 1; mes <= meses; mes++) {
			// interés sobre el saldo pendiente, no sobre el capital
			BigDecimal interes = centavos(saldo.multiply(tasa));
			if (mes == meses) {  // la última cuota absorbe el redondeo
				cuota = saldo.add(interes);
			}
			// el abono es la parte de la cuota que reduce el saldo
			BigDecimal abono = cuota.subtract(interes);
			saldo = saldo.subtract(abono);
			// el total debe coincidir con lo pagado menos lo prestado
			totalInteres = totalInteres.add(interes);
			System.out.printf("%4d %10s %10s %10s %10s%n",
					mes, cuota, interes, abono, saldo);
		}
		System.out.println("Total de intereses: " + totalInteres);
	}

	public static void main(String[] args) {
		// 1000.00 al 12 % anual (1 % mensual) en cuatro cuotas
		mostrarTabla(new BigDecimal("1000.00"), new BigDecimal("0.01"), 4);
	}
}
