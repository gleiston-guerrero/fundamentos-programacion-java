import java.util.Scanner;

public class EcuacionCuadratica {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		double a;
		double b;
		double c;
		double discriminante;
		double x1;
		double x2;
		
		System.out.print("Ingrese el valor de a: ");
		a = entrada.nextDouble();
		
		System.out.print("Ingrese el valor de b: ");
		b = entrada.nextDouble();
		
		System.out.print("Ingrese el valor de c: ");
		c = entrada.nextDouble();
		
		if (a == 0) {
			System.out.println("No es una ecuación cuadrática.");
		} else {
			discriminante = (b * b) - (4 * a * c);
			// Math.sqrt devuelve la raíz cuadrada
			if (discriminante > 0) {
				x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
				x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
				
				System.out.println("Tiene dos raíces reales diferentes:");
				System.out.println("x1 = " + x1);
				System.out.println("x2 = " + x2);
			} else {
				if (discriminante == 0) {
					x1 = (-b) / (2 * a);
					
					System.out.println("Tiene una raíz real doble:");
					System.out.println("x = " + x1);
				} else {
					System.out.println("Tiene dos raíces complejas conjugadas.");
				}
			}
		}
		
		entrada.close();
	}
}
