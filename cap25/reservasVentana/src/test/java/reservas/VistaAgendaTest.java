package reservas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalTime;
import org.junit.jupiter.api.Test;

class VistaAgendaTest {
	@Test
	void laAlturaEsProporcionalAlTiempo() {
		double ocho = VistaAgenda.altura(LocalTime.of(8, 0));
		double nueve = VistaAgenda.altura(LocalTime.of(9, 0));
		double nueveYMedia = VistaAgenda.altura(LocalTime.of(9, 30));
		assertEquals((nueve - ocho) / 2, nueveYMedia - nueve, 0.001);
	}
}
