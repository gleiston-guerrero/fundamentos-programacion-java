import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluadorExpresiones {
	private final Deque<Double> valores = new ArrayDeque<>();
	private final Deque<Character> operadores = new ArrayDeque<>();

	static double evaluar(String expresion) {
		return new EvaluadorExpresiones().procesar(expresion);
	}

	private double procesar(String texto) {
		boolean esperaOperando = true;  // alterna entre operando y operador
		int i = 0;
		while (i < texto.length()) {
			char c = texto.charAt(i);
			if (c == ' ') {
				i++;
			} else if (esperaOperando && (c >= '0' && c <= '9')) {
				int fin = i;
				while (fin < texto.length()
						&& esParteDeNumero(texto.charAt(fin))) {
					fin++;
				}
				String numero = texto.substring(i, fin);
				if (!numero.matches("[0-9]+([.][0-9]+)?")) {
					throw error("Número mal escrito en " + i);
				}
				valores.push(Double.parseDouble(numero));
				esperaOperando = false;
				i = fin;
			} else if (esperaOperando && c == '(') {
				operadores.push(c);
				i++;
			} else if (!esperaOperando && c == ')') {
				cerrarParentesis(i);
				i++;
			} else if (!esperaOperando && precedencia(c) > 0) {
				// Primero se aplican los de igual o mayor precedencia
				while (!operadores.isEmpty()
						&& precedencia(c) <= precedencia(operadores.peek())) {
					aplicar(operadores.pop());
				}
				operadores.push(c);
				esperaOperando = true;
				i++;
			} else {
				throw error("Símbolo inesperado en " + i);
			}
		}
		if (esperaOperando) {
			throw error("La expresión está incompleta.");
		}
		while (!operadores.isEmpty()) {
			char operador = operadores.pop();
			if (operador == '(') {
				throw error("Falta cerrar un paréntesis.");
			}
			aplicar(operador);
		}
		return valores.pop();
	}

	private static IllegalArgumentException error(String mensaje) {
		return new IllegalArgumentException(mensaje);
	}

	private static boolean esParteDeNumero(char c) {
		return (c >= '0' && c <= '9') || c == '.';
	}

	private void cerrarParentesis(int posicion) {
		while (!operadores.isEmpty() && operadores.peek() != '(') {
			aplicar(operadores.pop());
		}
		if (operadores.isEmpty()) {
			throw error("Cierre sobrante en " + posicion);
		}
		operadores.pop();  // descarta el paréntesis de apertura
	}

	private static int precedencia(char operador) {
		return switch (operador) {
			case '+', '-' -> 1;
			case '*', '/' -> 2;
			default -> 0;  // no es un operador; incluye el paréntesis
		};
	}

	private void aplicar(char operador) {
		double derecho = valores.pop();  // el último en entrar
		double izquierdo = valores.pop();
		if (operador == '/' && derecho == 0) {
			throw new ArithmeticException("División entre cero.");
		}
		valores.push(switch (operador) {
			case '+' -> izquierdo + derecho;
			case '-' -> izquierdo - derecho;
			case '*' -> izquierdo * derecho;
			default -> izquierdo / derecho;
		});
	}
}
