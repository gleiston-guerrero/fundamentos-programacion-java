package ahorro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PlanAhorroTest {
	@Test
	void sinInteresElSaldoEsLoAportado() {
		PlanAhorro plan = new PlanAhorro(100, 0, 10);
		assertEquals(12000, plan.saldos()[10], 0.001);
	}

	@Test
	void coincideConLaFormulaDeLaAnualidad() {
		double i = 0.05 / 12;
		double esperado = 100 * (Math.pow(1 + i, 120) - 1) / i;
		PlanAhorro plan = new PlanAhorro(100, 5, 10);
		assertEquals(esperado, plan.saldos()[10], 0.001);
	}

	@Test
	void rechazaUnPlanSinDuracion() {
		assertThrows(IllegalArgumentException.class,
				() -> new PlanAhorro(100, 5, 0));
	}
}
