package gastos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.swing.JTable;
import org.junit.jupiter.api.Test;

class GastosTest {
	private static Gasto gasto(String importe, String detalle) {
		return new Gasto(LocalDate.of(2027, 3, 1), "Ocio",
				new BigDecimal(importe), detalle);
	}

	@Test
	void laLineaSeRecuperaAunqueTengaPuntoYComa() {
		Gasto original = gasto("4.50", "cine; con palomitas");
		assertEquals(original, Gasto.deLinea(original.aLinea()));
	}

	@Test
	void rechazaImportesImposibles() {
		assertThrows(IllegalArgumentException.class, () -> gasto("0", ""));
		assertThrows(IllegalArgumentException.class,
				() -> gasto("1.005", ""));
	}

	@Test
	void alOrdenarCambiaLaFilaVisiblePeroNoLaDelModelo() {
		TablaGastos modelo = new TablaGastos();
		modelo.agregar(gasto("30.00", "a"));
		modelo.agregar(gasto("4.00", "b"));
		JTable tabla = new JTable(modelo);
		tabla.setAutoCreateRowSorter(true);
		tabla.getRowSorter().toggleSortOrder(2);  // por importe
		assertEquals(1, tabla.convertRowIndexToModel(0));
		modelo.eliminar(tabla.convertRowIndexToModel(0));
		assertEquals("a", modelo.gasto(0).detalle());
	}
}
