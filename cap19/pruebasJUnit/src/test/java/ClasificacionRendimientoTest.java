import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ClasificacionRendimientoTest {
	@Test
	void nueveEsSobresaliente() {  // valor límite de la categoría
		assertEquals("Sobresaliente",
			ClasificacionRendimiento.clasificarPromedio(9.0));
	}

	@ParameterizedTest  // la prueba se repite con cada línea de datos
	@CsvSource({"8.99, Aprobado", "7.0, Aprobado",
		"6.99, Requiere refuerzo", "0, Requiere refuerzo",
		"10, Sobresaliente", "10.1, Dato inválido", "-0.1, Dato inválido"})
	void clasificaLosValoresLimite(double promedio, String esperado) {
		assertEquals(esperado,
			ClasificacionRendimiento.clasificarPromedio(promedio));
	}
}
