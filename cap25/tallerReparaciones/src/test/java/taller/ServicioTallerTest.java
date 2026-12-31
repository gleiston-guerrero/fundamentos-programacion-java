package taller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ServicioTallerTest {
	private Connection conexion;
	private ServicioTaller servicio;

	@BeforeEach
	void abrir() throws SQLException {
		// Una base en memoria, nueva y vacía para cada prueba
		conexion = DriverManager.getConnection("jdbc:h2:mem:");
		servicio = new ServicioTaller(new OrdenDAOH2(conexion));
		servicio.recibir("Ana O'Brien", "Portátil", "No enciende");
	}

	@AfterEach
	void cerrar() throws SQLException {
		conexion.close();
	}

	private Orden unica() throws SQLException {
		return servicio.listar().get(0);
	}

	@Test
	void unaOrdenNuevaEstaRecibidaYSinCosto() throws SQLException {
		assertEquals(Estado.RECIBIDA, unica().estado());
		assertEquals("Ana O'Brien", unica().cliente());
		assertNull(unica().costo());
	}

	@Test
	void recorreLosEstadosEnOrdenYConservaElCosto() throws SQLException {
		servicio.avanzar(unica(), null);
		servicio.avanzar(unica(), new BigDecimal("35.50"));
		assertEquals(Estado.LISTA, unica().estado());
		servicio.avanzar(unica(), null);
		assertEquals(Estado.ENTREGADA, unica().estado());
		assertEquals(new BigDecimal("35.50"), unica().costo());
		assertThrows(IllegalStateException.class,
				() -> servicio.avanzar(unica(), null));
	}

	@Test
	void noTerminaSinUnCostoValido() throws SQLException {
		servicio.avanzar(unica(), null);
		for (BigDecimal costo : new BigDecimal[] {null,
				new BigDecimal("-1"), new BigDecimal("3.005")}) {
			assertThrows(IllegalArgumentException.class,
					() -> servicio.avanzar(unica(), costo));
		}
		assertEquals(Estado.EN_REPARACION, unica().estado());
	}

	@Test
	void rechazaDatosEnBlanco() throws SQLException {
		assertThrows(IllegalArgumentException.class,
				() -> servicio.recibir("Luis", " ", "Pantalla rota"));
		assertEquals(1, servicio.listar().size());
	}
}
