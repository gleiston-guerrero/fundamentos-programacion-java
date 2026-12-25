import java.util.Optional;

public class AsientosContiguos {
	record Bloque(int fila, int desde) {}

	// '.' es un asiento libre y 'X', uno ocupado
	static Optional<Bloque> buscar(char[][] sala, int cantidad) {
		if (cantidad <= 0) {
			throw new IllegalArgumentException("Cantidad no válida.");
		}
		for (int f = 0; f < sala.length; f++) {
			int columnas = sala[f].length;
			int libres = 0;           // asientos libres seguidos
			int mejorDesde = -1;
			int mejorDistancia = Integer.MAX_VALUE;
			for (int c = 0; c < columnas; c++) {
				libres = (sala[f][c] == '.') ? libres + 1 : 0;
				if (libres >= cantidad) {
					int desde = c - cantidad + 1;
					// Doble de la distancia entre ambos centros
					int distancia = Math.abs(2 * desde + cantidad - columnas);
					if (distancia < mejorDistancia) {
						mejorDistancia = distancia;
						mejorDesde = desde;
					}
				}
			}
			if (mejorDesde >= 0) {
				return Optional.of(new Bloque(f, mejorDesde));
			}
		}
		return Optional.empty();
	}

	static void ocupar(char[][] sala, Bloque bloque, int cantidad) {
		for (int c = bloque.desde(); c < bloque.desde() + cantidad; c++) {
			sala[bloque.fila()][c] = 'X';
		}
	}

	public static void main(String[] args) {
		char[][] sala = {
			"..XX.X..".toCharArray(),
			"X....X..".toCharArray(),
			"........".toCharArray()
		};
		int[] pedidos = {3, 2, 4, 6};
		for (int cantidad : pedidos) {
			Optional<Bloque> hallado = buscar(sala, cantidad);
			if (hallado.isPresent()) {
				Bloque b = hallado.get();
				// se ocupa ya, para que el siguiente pedido no use esos asientos
				ocupar(sala, b, cantidad);
				char letra = (char) ('A' + b.fila());
				// los índices empiezan en 0; los asientos se numeran desde 1
				System.out.println(cantidad + " asientos: fila " + letra
						+ ", del " + (b.desde() + 1)
						+ " al " + (b.desde() + cantidad));
			} else {
				System.out.println(cantidad + " asientos: no hay lugar");
			}
		}
		for (char[] fila : sala) {
			System.out.println(new String(fila));
		}
	}
}
