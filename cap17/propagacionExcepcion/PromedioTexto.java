public class PromedioTexto {
	static double convertir(String texto) {
		return Double.parseDouble(texto);  // falla si no es un número
	}

	static double promedio(String[] textos) {
		double suma = 0;
		for (String texto : textos) {
			suma += convertir(texto);
		}
		return suma / textos.length;
	}

	public static void main(String[] args) {
		String[] notas = {"8.5", "7,0", "9.2"};
		System.out.println("Promedio: " + promedio(notas));
		System.out.println("Fin del programa");  // no llega a ejecutarse
	}
}
