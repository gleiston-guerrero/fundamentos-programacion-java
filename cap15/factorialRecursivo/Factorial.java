public class Factorial {
	static long factorial(int n) {
		if (n < 0) {
			throw new IllegalArgumentException("n no puede ser negativo: " + n);
		}
		if (n <= 1) {  // caso base: se responde sin otra llamada
			return 1;
		}
		return n * factorial(n - 1);  // caso recursivo: un problema menor
	}

	public static void main(String[] args) {
		System.out.println("4! = " + factorial(4));
		// 21! ya no cabe en un long
		System.out.println("20! = " + factorial(20));
	}
}
