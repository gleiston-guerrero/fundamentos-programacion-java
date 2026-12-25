public class ErrorEjecucion {
	public static void main(String[] args) {
		int[] valores = {10, 20, 30};
		// los índices válidos van de 0 a valores.length - 1, es decir, de 0 a 2
		System.out.println(valores[3]); // Error en ejecucion: indice fuera de rango
	}
}
