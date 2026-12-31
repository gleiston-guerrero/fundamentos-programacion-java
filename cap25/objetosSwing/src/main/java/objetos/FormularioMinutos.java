package objetos;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormularioMinutos {
	// El diseñador crea estos objetos y los une con los del dibujo
	private JPanel panel;
	private JTextField horas;
	private JLabel resultado;
	private JButton convertir;

	public FormularioMinutos() {
		convertir.addActionListener(evento -> convertir());
	}

	private void convertir() {
		try {
			int minutos = Integer.parseInt(horas.getText().trim()) * 60;
			resultado.setText(minutos + " minutos");
		} catch (NumberFormatException e) {
			resultado.setText("Escriba un número entero");
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			FlatLightLaf.setup();
			JFrame ventana = new JFrame("De horas a minutos");
			ventana.setContentPane(new FormularioMinutos().panel);
			ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			ventana.pack();
			ventana.setLocationRelativeTo(null);
			ventana.setVisible(true);
		});
	}
}
