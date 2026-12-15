public class ValidacionNotas {
	
	// La regla de validación se escribe una sola vez
	public static boolean esNotaValida(double nota) {
		return nota >= 0.0 && nota <= 10.0;
	}
	
	public static void informar(int numero, double nota) {
		String estado = esNotaValida(nota) ? "valida" : "invalida";
		System.out.println("Nota " + numero + " " + estado);
	}
	
	public static void main(String[] args) {
		informar(1, 8.5);   // Nota 1 valida
		informar(2, 11.0);  // Nota 2 invalida
	}
}
