import java.util.List;

public class PruebaHerencia {
	public static void main(String[] args) {
		List<Bicicleta> flota = List.of(
			new Bicicleta("B-01"),
			new BicicletaElectrica("E-01", 80),
			new BicicletaElectrica("E-02", 10));

		for (Bicicleta b : flota) {      // no pregunta de qué clase es
			System.out.println(b.getCodigo() + ": "
				+ (b.isDisponible() ? "disponible" : "no disponible"));
		}
	}
}
