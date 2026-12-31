import java.util.Scanner;
public class MCM {
	// procedimiento auxiliar basado en el algoritmo de Euclides
	public static int calcularMCD(int a, int b) {  // recibe copias
		int resto;
		while (b != 0) {
			resto = a % b;
			a = b;
			b = resto;
		}
		return a;
	}
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int a;
		int b;
		int mcm;
		int divisor;
		System.out.print("Digite el primer número: ");
		a = entrada.nextInt();
		System.out.print("Digite el segundo número: ");
		b = entrada.nextInt();
		// si alguno es cero, el MCM es 0 sin más operaciones
		if (a == 0 || b == 0) {
			mcm = 0;
		} else {
			a = Math.abs(a);
			b = Math.abs(b);
			divisor = calcularMCD(a, b);
			mcm = a / divisor * b;   // divide antes: a * b puede exceder int
		}
		System.out.println("El mínimo común múltiplo es: " + mcm);
		entrada.close();
	}
}
