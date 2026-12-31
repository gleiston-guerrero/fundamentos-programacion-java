import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EstadisticasAcademicasTest {
	@Test
	void promediaTresNotas() {
		double[] notas = {8.5, 7.0, 9.2};
		double promedio = EstadisticasAcademicas.calcularPromedio(notas);
		assertEquals(8.2333, promedio, 0.0001);  // 0.0001: diferencia admitida
	}

	@Test
	void rechazaElArregloVacio() {
		assertThrows(IllegalArgumentException.class,
			() -> EstadisticasAcademicas.calcularPromedio(new double[0]));
	}
}
