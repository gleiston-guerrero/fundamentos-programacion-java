public class Sombreado {
	static int numero = 10;   // atributo de clase

	public static void main(String[] args) {
		int numero = 5;   // variable local con el mismo nombre
		System.out.println(numero);            // imprime 5
		System.out.println(Sombreado.numero);  // imprime 10
	}
}
