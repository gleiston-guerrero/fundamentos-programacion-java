import java.util.Scanner;

public class PromedioNValores {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int cantidad;
		int contador;
		double valor;
		double suma;
		double promedio;
		
		System.out.print("Ingrese la cantidad de valores: ");
		cantidad = entrada.nextInt();
		
		if (cantidad <= 0) {
			System.out.println("No se puede calcular el promedio.");
		} else {
			suma = 0;
			contador = 0;
			while (contador < cantidad) {
				System.out.print("Ingrese un valor: ");
				valor = entrada.nextDouble();
				suma = suma + valor;
				contador = contador + 1;
			}
			
			promedio = suma / cantidad;   // suma es double: división real
			
			System.out.println("El promedio es: " + promedio);
		}
		entrada.close();
	}
}
