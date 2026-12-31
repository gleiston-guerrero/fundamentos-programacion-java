package objetos;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaMinutos extends JFrame {
	// 1. Crear los objetos
	private final JTextField horas = new JTextField(12);
	private final JButton convertir = new JButton("Convertir");
	private final JLabel resultado = new JLabel("Escriba las horas");

	public VentanaMinutos() {
		super("De horas a minutos");
		// 2. Configurarlos y decidir qué hace el botón
		JLabel etiqueta = new JLabel("Horas");
		etiqueta.setLabelFor(horas);
		convertir.addActionListener(evento -> convertir());
		getRootPane().setDefaultButton(convertir);

		// 3. Agregarlos a un panel, y el panel a la ventana
		JPanel panel = new JPanel(new GridLayout(2, 2, 12, 12));
		panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panel.add(etiqueta);
		panel.add(horas);
		panel.add(resultado);
		panel.add(convertir);
		add(panel, BorderLayout.CENTER);

		// 4. Ajustar el tamaño al contenido y centrar la ventana
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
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
			new VentanaMinutos().setVisible(true);
		});
	}
}
