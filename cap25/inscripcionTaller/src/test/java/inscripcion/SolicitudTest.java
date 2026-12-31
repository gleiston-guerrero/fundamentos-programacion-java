package inscripcion;

import static org.junit.jupiter.api.Assertions.assertEquals;

import inscripcion.Solicitud.Campo;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class SolicitudTest {
	private static final LocalDate HOY = LocalDate.of(2027, 3, 15);

	private static Set<Campo> errores(String correo, LocalDate nacimiento) {
		return new Solicitud("Ana Vera", correo, nacimiento, "En línea",
				true).errores(HOY).keySet();
	}

	@Test
	void aceptaUnaSolicitudCorrecta() {
		assertEquals(Set.of(),
				errores("ana@ejemplo.com", LocalDate.of(2005, 1, 20)));
	}

	@Test
	void informaDeTodosLosErroresALaVez() {
		Solicitud vacia = new Solicitud("", "", null, null, false);
		assertEquals(EnumSet.allOf(Campo.class),
				vacia.errores(HOY).keySet());
	}

	@Test
	void admiteQuienCumpleLaEdadHoy() {
		assertEquals(Set.of(),
				errores("ana@ejemplo.com", LocalDate.of(2011, 3, 15)));
		assertEquals(Set.of(Campo.NACIMIENTO),
				errores("ana@ejemplo.com", LocalDate.of(2011, 3, 16)));
	}

	@Test
	void rechazaCorreosIncompletos() {
		LocalDate fecha = LocalDate.of(2005, 1, 20);
		for (String correo : new String[] {"ana", "ana@", "ana@ejemplo",
				"ana vera@ejemplo.com"}) {
			assertEquals(Set.of(Campo.CORREO), errores(correo, fecha));
		}
	}
}
