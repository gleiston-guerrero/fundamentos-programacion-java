package taller;

import java.awt.Color;
import java.awt.Component;
import java.util.Map;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

// El color acompaña al texto del estado, pero no lo sustituye
public class PintorEstado extends DefaultTableCellRenderer {
	private static final Map<Estado, Color> COLORES = Map.of(
			Estado.RECIBIDA, new Color(0xD3E1F0),
			Estado.EN_REPARACION, new Color(0xFBD3A6),
			Estado.LISTA, new Color(0xC5E8D0),
			Estado.ENTREGADA, new Color(0xE5E7EB));

	@Override
	public Component getTableCellRendererComponent(JTable tabla,
			Object valor, boolean elegida, boolean foco, int fila,
			int columna) {
		super.getTableCellRendererComponent(tabla, valor, false, false,
				fila, columna);
		setHorizontalAlignment(SwingConstants.CENTER);
		setBackground(COLORES.get(valor));
		setForeground(Color.BLACK);
		return this;
	}
}
