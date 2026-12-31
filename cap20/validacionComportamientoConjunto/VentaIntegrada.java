import java.math.BigDecimal;
public class VentaIntegrada {
	public static boolean montoValido(BigDecimal monto) {
		return monto.signum() >= 0;
	}
	
	public static BigDecimal calcularDescuento(BigDecimal monto) {
		return monto.compareTo(new BigDecimal("100")) >= 0
			? monto.multiply(new BigDecimal("0.10")) : BigDecimal.ZERO;
	}
	
	public static BigDecimal calcularImpuesto(BigDecimal subtotal) {
		return subtotal.multiply(new BigDecimal("0.15"));
	}
	
	public static void mostrarResumen(BigDecimal montoOriginal) {
		if (!montoValido(montoOriginal)) {
			System.out.println("Monto inválido.");
			return;
		}
		BigDecimal descuento = calcularDescuento(montoOriginal);
		BigDecimal subtotal = montoOriginal.subtract(descuento);
		BigDecimal impuesto = calcularImpuesto(subtotal);
		BigDecimal total = subtotal.add(impuesto);
		
		System.out.printf("Monto original: %.2f%n", montoOriginal);
		System.out.printf("Descuento: %.2f%n", descuento);
		System.out.printf("Subtotal: %.2f%n", subtotal);
		System.out.printf("Impuesto: %.2f%n", impuesto);
		System.out.printf("Total: %.2f%n", total);
	}
	
	public static void main(String[] args) {
		mostrarResumen(new BigDecimal("150"));
	}
}
