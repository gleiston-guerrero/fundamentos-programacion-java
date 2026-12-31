import java.math.BigDecimal;
public class RefactorizacionEjemplo {
	public static boolean esValido(BigDecimal monto) {
		return monto.signum() >= 0;
	}
	
	public static BigDecimal calcularDescuento(BigDecimal monto) {
		if (monto.compareTo(new BigDecimal("100")) >= 0) {
			return monto.multiply(new BigDecimal("0.10"));
		}
		return BigDecimal.ZERO;
	}
	
	public static BigDecimal calcularTotal(BigDecimal monto) {
		if (!esValido(monto)) {
			throw new IllegalArgumentException("Monto inválido.");
		}
		
		BigDecimal descuento = calcularDescuento(monto);
		return monto.subtract(descuento);
	}
	
	public static void main(String[] args) {
		System.out.println(calcularTotal(new BigDecimal("150"))); // 135.00
		System.out.println(calcularTotal(new BigDecimal("80")));  // 80
	}
}
