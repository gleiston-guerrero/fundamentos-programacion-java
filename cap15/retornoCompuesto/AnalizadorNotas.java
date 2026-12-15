public class AnalizadorNotas {   // va en su propio archivo .java
	public static ResultadoPromedio analizar(double[] notas) {
		if (notas == null || notas.length == 0) {
			return new ResultadoPromedio(0.0, 0, false);
		}
		
		double suma = 0.0;
		for (double nota : notas) {
			suma += nota;
		}
		return new ResultadoPromedio(suma / notas.length, notas.length, true);
	}
}
