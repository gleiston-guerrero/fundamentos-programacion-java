public class OperacionesBasicas {
	
	public static int sumar(int a, int b) {
		return a + b;
	}
	// void indica que el método no devuelve ningún valor
	public static void mostrarResultado(int resultado) {
		System.out.println("Resultado: " + resultado);
	}
	
	public static void main(String[] args) {
		int total = sumar(15, 27);  // 15 y 27 se copian en a y b
		mostrarResultado(total);
	}
}
