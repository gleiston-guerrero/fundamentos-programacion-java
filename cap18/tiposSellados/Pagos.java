import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
// Archivo: Pagos.java (nombre de su única clase public)
sealed interface MedioPago permits Efectivo, Tarjeta, Saldo {}
record Efectivo() implements MedioPago {}
record Tarjeta(String banco, BigDecimal porcentaje) implements MedioPago {}
record Saldo(String documento) implements MedioPago {}

public class Pagos {
	static BigDecimal comision(MedioPago medio, BigDecimal importe) {
		return switch (medio) {          // sin default: están todos
			case Efectivo e -> new BigDecimal("0.00");
			// t ya es de tipo Tarjeta: no hace falta convertirlo con un cast
			case Tarjeta t -> importe.multiply(t.porcentaje())
				.setScale(2, RoundingMode.HALF_UP);
			case Saldo s -> new BigDecimal("0.00");
		};
	}

	public static void main(String[] args) {
		BigDecimal importe = new BigDecimal("6.00");
		List<MedioPago> medios = List.of(new Efectivo(),
			new Tarjeta("Banco Uno", new BigDecimal("0.03")),
			new Saldo("0912"));
		for (MedioPago medio : medios) {
			System.out.println(medio + " -> " + comision(medio, importe));
		}
	}
}
