package tema;

import java.awt.BorderLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

// Etiqueta, control y aviso de error, siempre juntos
public class Campo extends JPanel {
	private final JComponent control;
	private final JLabel aviso = Tema.estilo(new JLabel(" "), "aviso");

	public Campo(String texto, char tecla, JComponent control) {
		super(new BorderLayout(0, 4));
		this.control = control;
		JLabel etiqueta = Tema.estilo(new JLabel(texto), "etiqueta");
		etiqueta.setLabelFor(control);
		etiqueta.setDisplayedMnemonic(tecla);  // Alt + tecla lleva al campo
		setOpaque(false);
		add(etiqueta, BorderLayout.NORTH);
		add(control, BorderLayout.CENTER);
		add(aviso, BorderLayout.SOUTH);
	}

	public void error(String mensaje) {
		aviso.setText(mensaje);
		control.putClientProperty("JComponent.outline", "error");
		control.requestFocusInWindow();
	}

	public void sinError() {
		aviso.setText(" ");  // el espacio conserva la altura del renglón
		control.putClientProperty("JComponent.outline", null);
	}
}
