package tema;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;

// Piezas con la identidad visual común; los colores, en los .properties
public final class Tema {
	private Tema() {}

	public static void aplicar(boolean oscuro) {
		FlatLaf.registerCustomDefaultsSource("tema");  // carpeta de recursos
		if (oscuro) {
			FlatDarkLaf.setup();
		} else {
			FlatLightLaf.setup();
		}
		FlatLaf.updateUI();  // redibuja las ventanas ya abiertas
	}

	public static <T extends JComponent> T estilo(T pieza, String clase) {
		pieza.putClientProperty(FlatClientProperties.STYLE_CLASS, clase);
		return pieza;
	}

	public static JPanel cabecera(String titulo, String lema, String icono) {
		JPanel textos = new JPanel(new GridLayout(2, 1));
		textos.setOpaque(false);
		textos.add(estilo(new JLabel(titulo), "titulo"));
		textos.add(estilo(new JLabel(lema), "lema"));
		JPanel panel = panel("cabecera", new BorderLayout(16, 0), 18);
		panel.add(new JLabel(new FlatSVGIcon("iconos/" + icono, 52, 52)),
				BorderLayout.WEST);
		panel.add(textos, BorderLayout.CENTER);
		return panel;
	}

	public static JPanel panel(String clase, LayoutManager orden,
			int margen) {
		JPanel panel = estilo(new JPanel(orden), clase);
		panel.setBorder(BorderFactory.createEmptyBorder(
				margen, margen, margen, margen));
		return panel;
	}

	// Una cifra grande con su leyenda debajo
	public static JPanel dato(JLabel cifra, String leyenda, String clase) {
		JPanel panel = panel(clase, new GridLayout(2, 1), 12);
		panel.add(estilo(cifra, "cifra"));
		panel.add(estilo(new JLabel(leyenda), "leyenda"));
		return panel;
	}

	// Escribe los importes de una tabla con dos decimales
	public static TableCellRenderer importes() {
		DefaultTableCellRenderer pintor = new DefaultTableCellRenderer() {
			@Override
			protected void setValue(Object valor) {
				setText(valor == null ? ""
						: String.format("%,.2f", valor));
			}
		};
		pintor.setHorizontalAlignment(SwingConstants.RIGHT);
		return pintor;
	}
}
