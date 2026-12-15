public class MatrizClientes {
	public static void main(String[] args) {
		
		// Cada fila representa un cliente
		// Cada columna representa un atributo: [edad, saldo]
		int[][] datos = {{25, 1500}, {30, 2300}, {28, 1800}};
		
		// Acceso: cliente 2 (fila 1), saldo (columna 1)
		System.out.println("Saldo del cliente 2: " + datos[1][1]);
	}
}
