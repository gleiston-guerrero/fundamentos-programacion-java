import java.util.Scanner;

public class MCD {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		int num1;
		int num2;
		int resto;
		int aux;
		
		System.out.print("Digite el primer número: ");
		num1 = entrada.nextInt();
		
		System.out.print("Ingrese el segundo valor: ");
		num2 = entrada.nextInt();
		
		if (num1 < 0) {
			num1 = Math.abs(num1);
		}
		if (num2 < 0) {
			num2 = Math.abs(num2);
		}
		
		if (num1 < num2) {
			aux = num1;   // sin aux se perdería num1
			num1 = num2;
			num2 = aux;
		}
		
		// cada vuelta reemplaza (num1, num2) por (num2, resto)
		while (num2 > 0) {
			resto = num1 % num2;
			num1 = num2;
			num2 = resto;
		}
		
		System.out.println("El MCD es: " + num1);
		
		entrada.close();
	}
}
