import java.math.BigDecimal;

public class ComparadorTarifas {
	static void mostrar(String nombre, PoliticaTarifa tarifa, int minutos) {
		System.out.println(nombre + ", " + minutos + " min: "
			+ tarifa.calcular(minutos));
	}

	public static void main(String[] args) {
		PoliticaTarifa normal = new TarifaPorMinuto(new BigDecimal("0.05"));
		PoliticaTarifa diaria = new TarifaConTope(normal,
			new BigDecimal("6.00"));

		// la misma llamada se comporta según la política recibida
		mostrar("Normal", normal, 90);
		mostrar("Diaria", diaria, 90);
		mostrar("Normal", normal, 200);
		mostrar("Diaria", diaria, 200);
	}
}
