package gastos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

// Adapta una lista de gastos a lo que JTable necesita preguntar
public class TablaGastos extends AbstractTableModel {
	private static final String[] TITULOS =
			{"Fecha", "Categoría", "Importe", "Detalle"};
	private static final Class<?>[] TIPOS =
			{LocalDate.class, String.class, BigDecimal.class, String.class};
	private final List<Gasto> gastos = new ArrayList<>();

	@Override
	public int getRowCount() { return gastos.size(); }
	@Override
	public int getColumnCount() { return TITULOS.length; }

	@Override
	public String getColumnName(int columna) { return TITULOS[columna]; }

	@Override
	public Class<?> getColumnClass(int columna) { return TIPOS[columna]; }

	@Override
	public Object getValueAt(int fila, int columna) {
		Gasto g = gastos.get(fila);
		return switch (columna) {
			case 0 -> g.fecha();
			case 1 -> g.categoria();
			case 2 -> g.importe();
			default -> g.detalle();
		};
	}

	public Gasto gasto(int fila) { return gastos.get(fila); }
	public List<Gasto> todos() { return List.copyOf(gastos); }

	public void agregar(Gasto gasto) {
		gastos.add(gasto);
		fireTableRowsInserted(gastos.size() - 1, gastos.size() - 1);
	}

	public void eliminar(int fila) {
		gastos.remove(fila);
		fireTableRowsDeleted(fila, fila);
	}
}
