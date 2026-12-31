package pintura;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import tema.Campo;
import tema.Tema;

public class VentanaPintura extends JFrame {
	private final JTextField ancho = new JTextField(15);
	private final JTextField alto = new JTextField(15);
	private final JTextField huecos = new JTextField("0", 15);
	private final JSpinner manos = new JSpinner(
			new SpinnerNumberModel(2, 1, 5, 1));
	private final Campo campoAncho = new Campo("Ancho (m)", 'A', ancho);
	private final Campo campoAlto = new Campo("Alto (m)", 'L', alto);
	private final Campo campoHuecos =
			new Campo("Puertas y ventanas (m²)", 'P', huecos);
	private final JLabel superficie = new JLabel("–");
	private final JLabel litros = new JLabel("–");
	private final JLabel latas = new JLabel("–");

	public VentanaPintura() {
		super("Presupuesto de pintura");
		JPanel formulario = Tema.panel("tarjeta",
				new GridLayout(2, 2, 18, 4), 20);
		formulario.add(campoAncho);
		formulario.add(campoAlto);
		formulario.add(campoHuecos);
		formulario.add(new Campo("Manos de pintura", 'M', manos));

		JPanel resultado = new JPanel(new GridLayout(1, 3, 12, 0));
		resultado.add(Tema.dato(superficie, "m² por pintar", "dato"));
		resultado.add(Tema.dato(litros, "litros de pintura", "dato"));
		resultado.add(Tema.dato(latas, "latas de 4 litros", "destacado"));

		JButton calcular = Tema.estilo(new JButton("Calcular"), "principal");
		calcular.addActionListener(evento -> calcular());
		getRootPane().setDefaultButton(calcular);  // también con Intro

		JPanel cuerpo = Tema.panel("fondo", new BorderLayout(0, 16), 18);
		cuerpo.add(formulario, BorderLayout.NORTH);
		cuerpo.add(calcular, BorderLayout.CENTER);
		cuerpo.add(resultado, BorderLayout.SOUTH);
		add(Tema.cabecera("¿Cuánta pintura necesita?",
				"Escriba las medidas de la pared", "rodillo.svg"),
				BorderLayout.NORTH);
		add(cuerpo, BorderLayout.CENTER);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);  // centrada en la pantalla
	}

	private void calcular() {
		for (JLabel cifra : new JLabel[] {superficie, litros, latas}) {
			cifra.setText("–");  // un resultado anterior ya no vale
		}
		try {
			Presupuesto p = Presupuesto.calcular(
					leer(ancho, campoAncho, false),
					leer(alto, campoAlto, false),
					leer(huecos, campoHuecos, true), (int) manos.getValue());
			superficie.setText(String.format("%.2f", p.superficie()));
			litros.setText(String.format("%.2f", p.litros()));
			latas.setText(String.valueOf(p.latas()));
		} catch (NumberFormatException e) {
			// leer ya mostró el aviso junto al campo
		} catch (IllegalArgumentException e) {
			campoHuecos.error("Ocupan toda la pared.");
		}
	}

	// Admite coma o punto decimal
	private static BigDecimal leer(JTextField control, Campo campo,
			boolean admiteCero) {
		campo.sinError();
		try {
			String texto = control.getText().trim().replace(',', '.');
			BigDecimal valor = new BigDecimal(texto);
			if (valor.signum() > 0 || admiteCero && valor.signum() == 0) {
				return valor;
			}
			throw new NumberFormatException("Fuera de rango: " + texto);
		} catch (NumberFormatException e) {
			campo.error("Escriba un número positivo.");
			throw e;
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Tema.aplicar(false);
			new VentanaPintura().setVisible(true);
		});
	}
}
