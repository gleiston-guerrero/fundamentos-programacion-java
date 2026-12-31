package taller;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TablaOrdenes extends AbstractTableModel {
	private static final String[] TITULOS = {"N.º", "Cliente", "Equipo",
			"Falla", "Recibida", "Estado", "Costo"};
	private List<Orden> ordenes = List.of();

	public void mostrar(List<Orden> nuevas) {
		ordenes = nuevas;
		fireTableDataChanged();
	}

	public Orden orden(int fila) { return ordenes.get(fila); }

	@Override
	public int getRowCount() { return ordenes.size(); }

	@Override
	public int getColumnCount() { return TITULOS.length; }

	@Override
	public String getColumnName(int columna) { return TITULOS[columna]; }

	@Override
	public Object getValueAt(int fila, int columna) {
		Orden o = ordenes.get(fila);
		return switch (columna) {
			case 0 -> o.numero();
			case 1 -> o.cliente();
			case 2 -> o.equipo();
			case 3 -> o.falla();
			case 4 -> o.recibida();
			case 5 -> o.estado();
			default -> o.costo();
		};
	}
}
