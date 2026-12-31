import java.util.Scanner;
public class Palindromo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese una palabra: ");
		String palabra = sc.nextLine();
		// Construcción de la inversión (for decreciente del pseudocódigo).
		String invertida = "";
		for (int i = palabra.length() - 1; i >= 0; i--) {
			invertida += palabra.charAt(i);
		}
		if (palabra.equals(invertida)) {
			System.out.println(palabra + " es palabra palíndroma");
		} else {
			System.out.println(palabra + " NO es palabra palíndroma");
		}
		sc.close();
	}
}
