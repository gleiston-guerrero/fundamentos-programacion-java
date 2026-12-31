import java.util.Arrays;

public class OrdenamientoVector {
	static void ordenarDescendente(double[] vector) {
		for (int i = 0; i < vector.length - 1; i++) {
			for (int j = i + 1; j < vector.length; j++) {
				if (vector[i] < vector[j]) {  // con > quedaría ascendente
					double auxiliar = vector[i];
					vector[i] = vector[j];
					vector[j] = auxiliar;
				}
			}
		}
	}

	public static void main(String[] args) {
		double[] valores = {3.5, 8.0, 1.2, 6.4};
		ordenarDescendente(valores);
		System.out.println("Método propio: " + Arrays.toString(valores));

		double[] otros = {3.5, 8.0, 1.2, 6.4};
		Arrays.sort(otros);  // siempre en orden ascendente
		System.out.println("Arrays.sort:   " + Arrays.toString(otros));
	}
}
