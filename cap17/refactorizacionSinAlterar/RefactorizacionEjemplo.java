public class RefactorizacionEjemplo {
	
	public static boolean esValido(double monto) {
		return monto >= 0.0;
	}
	
	public static double calcularDescuento(double monto) {
		if (monto >= 100.0) {
			return monto * 0.10;
		}
		return 0.0;
	}
	
	public static double calcularTotal(double monto) {
		if (!esValido(monto)) {
			throw new IllegalArgumentException("Monto inválido.");
		}
		
		double descuento = calcularDescuento(monto);
		return monto - descuento;
	}
	
	public static void main(String[] args) {
		System.out.println(calcularTotal(150.0)); // 135.0
		System.out.println(calcularTotal(80.0));  // 80.0
	}
}
