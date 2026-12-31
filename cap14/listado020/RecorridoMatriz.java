public class RecorridoMatriz {
	public static void main(String[] args) {
		
		// Matriz de 3 x 3 inicializada fila por fila
		int[][] matriz = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		
		// Recorrido de filas y columnas
		for (int i = 0; i < matriz.length; i++) {          // Filas
			for (int j = 0; j < matriz[i].length; j++) {   // Columnas
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();   // fin de la fila: salto de línea
		}
	}
}
