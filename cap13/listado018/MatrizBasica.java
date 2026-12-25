public class MatrizBasica {
	public static void main(String[] args) {
		
		// Declaración de una matriz de 3 filas y 3 columnas
		int[][] matriz = new int[3][3];
		
		// Asignación de valores a posiciones específicas
		matriz[0][0] = 10;
		matriz[1][2] = 25;   // segunda fila, tercera columna
		matriz[2][1] = 40;
		
		// Acceso a un elemento de la matriz
		System.out.println("Valor en [1][2]: " + matriz[1][2]);
	}
}
