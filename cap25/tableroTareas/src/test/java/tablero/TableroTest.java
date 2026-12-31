package tablero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tablero.Tablero.Estado;

class TableroTest {
	private final Tablero tablero = new Tablero();

	@BeforeEach
	void prepararCuatroTareas() {
		List.of("a", "b", "c", "d").forEach(tablero::agregar);
	}

	@Test
	void unaTareaEstaEnUnaSolaColumna() {
		tablero.mover("a", Estado.TERMINADA);
		assertEquals(List.of("b", "c", "d"),
				tablero.tareas(Estado.PENDIENTE));
		assertEquals(List.of("a"), tablero.tareas(Estado.TERMINADA));
	}

	@Test
	void laCuartaTareaEnCursoSeRechazaSinPerderse() {
		List.of("a", "b", "c").forEach(
				t -> tablero.mover(t, Estado.EN_CURSO));
		assertThrows(IllegalStateException.class,
				() -> tablero.mover("d", Estado.EN_CURSO));
		assertEquals(Estado.PENDIENTE, tablero.estado("d"));
	}

	@Test
	void terminarUnaDejaSitioAOtra() {
		laCuartaTareaEnCursoSeRechazaSinPerderse();
		tablero.mover("b", Estado.TERMINADA);
		tablero.mover("d", Estado.EN_CURSO);
		assertEquals(List.of("a", "c", "d"),
				tablero.tareas(Estado.EN_CURSO));
	}

	@Test
	void soltarEnLaMismaColumnaNoCambiaNada() {
		tablero.mover("a", Estado.PENDIENTE);
		assertEquals(List.of("a", "b", "c", "d"),
				tablero.tareas(Estado.PENDIENTE));
	}

	@Test
	void rechazaTareasVaciasORepetidas() {
		assertThrows(IllegalArgumentException.class,
				() -> tablero.agregar(" "));
		assertThrows(IllegalArgumentException.class,
				() -> tablero.agregar("a"));
	}
}
