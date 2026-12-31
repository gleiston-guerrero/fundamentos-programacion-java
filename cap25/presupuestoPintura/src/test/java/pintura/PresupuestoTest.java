package pintura;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PresupuestoTest {
	private static int latas(String ancho, String alto, String huecos,
			int manos) {
		return Presupuesto.calcular(new BigDecimal(ancho),
				new BigDecimal(alto), new BigDecimal(huecos), manos).latas();
	}

	@Test
	void unaLataExacta() {
		assertEquals(1, latas("8", "2.5", "0", 2));  // 20 m², 4 litros
	}

	@Test
	void unPocoMasExigeOtraLata() {
		assertEquals(2, latas("8.01", "2.5", "0", 2));
	}

	@Test
	void losHuecosSeDescuentan() {
		assertEquals(1, latas("10", "2.5", "5", 2));
	}

	@Test
	void rechazaMedidasImposibles() {
		assertThrows(IllegalArgumentException.class,
				() -> latas("0", "2.5", "0", 2));
		assertThrows(IllegalArgumentException.class,
				() -> latas("2", "2", "4", 2));
	}
}
