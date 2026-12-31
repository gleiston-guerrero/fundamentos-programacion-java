public class Fibonacci {
	static long llamadas = 0;  // cuenta cuántas veces se invoca recursivo

	static long recursivo(int n) {
		llamadas++;
		if (n < 2) {
			return n;
		}
		return recursivo(n - 1) + recursivo(n - 2);
	}

	static long iterativo(int n) {
		long actual = 0;
		long siguiente = 1;
		for (int i = 0; i < n; i++) {
			long suma = actual + siguiente;
			actual = siguiente;
			siguiente = suma;
		}
		return actual;
	}

	public static void main(String[] args) {
		System.out.println("Recursivo: " + recursivo(30)
			+ " con " + llamadas + " llamadas");
		System.out.println("Iterativo: " + iterativo(30) + " con 30 vueltas");
	}
}
