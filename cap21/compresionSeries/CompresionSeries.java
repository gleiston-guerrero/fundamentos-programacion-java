public class CompresionSeries {
	static String comprimir(String texto) {
		StringBuilder salida = new StringBuilder();
		int i = 0;
		while (i < texto.length()) {
			char simbolo = texto.charAt(i);
			if (Character.isDigit(simbolo)) {
				throw new IllegalArgumentException("El texto tiene dígitos.");
			}
			int fin = i;
			while (fin < texto.length() && texto.charAt(fin) == simbolo) {
				fin++;  // avanza hasta un símbolo distinto
			}
			salida.append(fin - i).append(simbolo);
			i = fin;  // la siguiente serie empieza donde terminó esta
		}
		return salida.toString();
	}

	static String descomprimir(String codigo) {
		StringBuilder salida = new StringBuilder();
		int cantidad = 0;
		for (char c : codigo.toCharArray()) {
			if (c >= '0' && c <= '9') {
				cantidad = cantidad * 10 + (c - '0');  // varias cifras
			} else {
				if (cantidad == 0) {
					throw new IllegalArgumentException("Falta una cantidad.");
				}
				salida.append(String.valueOf(c).repeat(cantidad));
				cantidad = 0;
			}
		}
		if (cantidad != 0) {
			throw new IllegalArgumentException("Falta el símbolo final.");
		}
		return salida.toString();
	}

	public static void main(String[] args) {
		String[] muestras = {"", "A", "AAAABBBCCD", "ABCD",
				"NNNNNNNNNNNNBB"};
		for (String original : muestras) {
			String codigo = comprimir(original);
			boolean recuperado = descomprimir(codigo).equals(original);
			System.out.println("[" + original + "] -> [" + codigo + "] "
					+ original.length() + " a " + codigo.length()
					+ (recuperado ? " OK" : " FALLA"));
		}
	}
}
