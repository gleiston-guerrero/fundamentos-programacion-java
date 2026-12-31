import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PruebasAlquiler {
	static void verificar(String caso, boolean correcto) {
		System.out.println((correcto ? "OK     " : "FALLO  ") + caso);
	}

	static boolean rechaza(Runnable accion) {  // ¿lanza la excepción?
		try {
			accion.run();
			return false;
		} catch (IllegalStateException e) {
			return true;
		}
	}

	public static void main(String[] args) {
		PoliticaTarifa tarifa = new TarifaConTope(
			new TarifaPorMinuto(new BigDecimal("0.05")),
			new BigDecimal("6.00"));
		ServicioAlquiler servicio = new ServicioAlquiler(tarifa);
		LocalDateTime nueve = LocalDateTime.of(2026, 5, 4, 9, 0);
		Socio ana = new Socio("0912", "ana@correo.ec");
		Socio luis = new Socio("0913", "luis@correo.ec");
		Bicicleta b1 = new Bicicleta("B-01");

		Alquiler primero = servicio.abrir(ana, b1, nueve);
		verificar("P1 la bicicleta queda en uso", !b1.isDisponible());
		verificar("P2 un socio, un alquiler", rechaza(
			() -> servicio.abrir(ana, new Bicicleta("B-02"), nueve)));
		verificar("P3 bicicleta ocupada", rechaza(
			() -> servicio.abrir(luis, b1, nueve)));
		verificar("P4 40 min cuestan 2.00", primero.cerrar(
			nueve.plusMinutes(40), 6.5).equals(new BigDecimal("2.00")));
		verificar("P5 no se cierra dos veces", rechaza(
			() -> primero.cerrar(nueve.plusMinutes(50), 1.0)));
		verificar("P6 eléctrica sin carga", rechaza(
			() -> servicio.abrir(luis,
				new BicicletaElectrica("E-01", 19), nueve)));
		Alquiler largo = servicio.abrir(luis, b1, nueve.plusHours(1));
		verificar("P7 el tope limita a 6.00", largo.cerrar(
			nueve.plusHours(5), 18.0).equals(new BigDecimal("6.00")));
		verificar("P8 kilometraje acumulado", b1.getKilometros() == 24.5);
	}
}
