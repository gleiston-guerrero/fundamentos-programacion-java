public class VentaIntegrada {
	
	public static boolean montoValido(double monto) {
		return monto >= 0.0;
	}
	
	public static double calcularDescuento(double monto) {
		return monto >= 100.0 ? monto * 0.10 : 0.0;
	}
	
	public static double calcularImpuesto(double subtotal) {
		return subtotal * 0.12;
	}
	
	public static void mostrarResumen(double montoOriginal) {
		if (!montoValido(montoOriginal)) {
			System.out.println("Monto inválido.");
			return;
		}
		
		double descuento = calcularDescuento(montoOriginal);
		double subtotal = montoOriginal - descuento;
		double impuesto = calcularImpuesto(subtotal);
		double total = subtotal + impuesto;
		
		System.out.println("Monto original: " + montoOriginal);
		System.out.println("Descuento: " + descuento);
		System.out.println("Subtotal: " + subtotal);
		System.out.println("Impuesto: " + impuesto);
		System.out.println("Total: " + total);
	}
	
	public static void main(String[] args) {
		mostrarResumen(150.0);
	}
}
