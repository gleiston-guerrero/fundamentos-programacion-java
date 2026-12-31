public class OrdenBloques {
	static int dividir(int total, int partes) {
		try {
			System.out.println("  try: antes de dividir");
			int resultado = total / partes;
			System.out.println("  try: después de dividir");
			return resultado;
		} catch (ArithmeticException e) {
			System.out.println("  catch: " + e.getMessage());
			return 0;
		} finally {
			// se ejecuta en los dos casos, incluso después de un return
			System.out.println("  finally");
		}
	}

	public static void main(String[] args) {
		System.out.println("Con 4 partes");
		System.out.println("Resultado: " + dividir(20, 4));
		System.out.println("Con 0 partes");
		System.out.println("Resultado: " + dividir(20, 0));
	}
}
