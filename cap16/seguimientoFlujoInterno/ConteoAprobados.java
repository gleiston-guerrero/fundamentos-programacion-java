public class ConteoAprobados {
	
	public static int contarAprobados(double[] notas) {
		int contador = 0;
		
		for (int i = 0; i < notas.length; i++) {
			System.out.println("Iteracion " + i + " | nota = " + notas[i]
			+ " | contador antes = " + contador);
			
			if (notas[i] >= 7.0) {
				contador++;
				System.out.println("  Se incrementa contador.");
			}
			
			System.out.println("contador despues = " + contador);
		}
		
		return contador;
	}
	
	public static void main(String[] args) {
		double[] notas = {8.0, 5.5, 9.1, 6.8, 7.0};
		int total = contarAprobados(notas);
		System.out.println("Total de aprobados: " + total);
	}
}
