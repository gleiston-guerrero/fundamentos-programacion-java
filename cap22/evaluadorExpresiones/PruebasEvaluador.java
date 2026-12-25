public class PruebasEvaluador {
	private static int fallos = 0;

	private static void espera(String expresion, double esperado) {
		double obtenido = EvaluadorExpresiones.evaluar(expresion);
		boolean correcto = Math.abs(obtenido - esperado) < 1e-9;
		informar(expresion + " = " + obtenido, correcto);
	}

	private static void esperaError(String expresion) {
		try {
			EvaluadorExpresiones.evaluar(expresion);
			informar(expresion + " no fue rechazada", false);
		} catch (IllegalArgumentException | ArithmeticException e) {
			informar(expresion + " -> " + e.getMessage(), true);
		}
	}

	private static void informar(String detalle, boolean correcto) {
		System.out.println((correcto ? "[OK]    " : "[FALLA] ") + detalle);
		if (!correcto) {
			fallos++;
		}
	}

	public static void main(String[] args) {
		espera("2 + 3 * 4", 14);
		espera("(2 + 3) * 4", 20);
		espera("20 - 5 - 3", 12);
		espera("100 / 10 / 5", 2);
		espera("2 * (3 + (4 - 1)) / 4", 3);
		espera("1.5 * 4", 6);
		esperaError("2 + ");
		esperaError("2 3");
		esperaError("(2 + 3");
		esperaError("2 + 3)");
		esperaError("8 / (4 - 4)");
		esperaError("1.2.3 + 1");
		System.out.println("Casos fallidos: " + fallos);
	}
}
