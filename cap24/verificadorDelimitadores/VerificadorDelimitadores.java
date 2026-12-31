import java.util.ArrayDeque;
import java.util.Deque;

public class VerificadorDelimitadores {
	record Apertura(char simbolo, int posicion) {}

	static char cierreDe(char apertura) {
		return switch (apertura) {
			case '(' -> ')';
			case '[' -> ']';
			default -> '}';
		};
	}

	static String verificar(String texto) {
		// ArrayDeque como pila: push apila y pop toma la última
		Deque<Apertura> pendientes = new ArrayDeque<>();
		for (int i = 0; i < texto.length(); i++) {
			char c = texto.charAt(i);
			if (c == '(' || c == '[' || c == '{') {
				pendientes.push(new Apertura(c, i));
			} else if (c == ')' || c == ']' || c == '}') {
				if (pendientes.isEmpty()) {
					return "Posición " + i + ": " + c + " sin apertura.";
				}
				Apertura ultima = pendientes.pop();
				char esperado = cierreDe(ultima.simbolo());
				if (c != esperado) {
					return "Posición " + i + ": se esperaba " + esperado
							+ " y se encontró " + c + ".";
				}
			}
		}
		// si quedan aperturas en la pila, alguna no se cerró
		if (!pendientes.isEmpty()) {
			Apertura ultima = pendientes.peek();
			return "Posición " + ultima.posicion() + ": " + ultima.simbolo()
					+ " sin cierre.";
		}
		return "Delimitadores correctos.";
	}

	public static void main(String[] args) {
		String[] muestras = {"a[i] = (b + c) * 2;", "f(x[1)]",
				"if (a > b) }", "{ (a + b)"};
		for (String muestra : muestras) {
			System.out.println(muestra + "  =>  " + verificar(muestra));
		}
	}
}
