package taller;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import tema.Campo;
import tema.Tema;

public class VentanaTaller extends JFrame {
	// Una operación que puede fallar por las reglas o por la base de datos
	private interface Operacion { void ejecutar() throws SQLException; }

	private final ServicioTaller servicio;
	private final TablaOrdenes modelo = new TablaOrdenes();
	private final JTable tabla = new JTable(modelo);
	private final JComboBox<Object> filtro = new JComboBox<>();
	private final JButton avanzar = new JButton("Avanzar");
	private final Map<Estado, JLabel> cuentas = new EnumMap<>(Estado.class);

	public VentanaTaller(ServicioTaller servicio) {
		super("Taller de reparaciones");
		this.servicio = servicio;
		JPanel datos = new JPanel(new GridLayout(1, 0, 12, 0));
		filtro.addItem("Todas las órdenes");
		for (Estado estado : Estado.values()) {
			filtro.addItem(estado);
			cuentas.put(estado, new JLabel("0"));
			datos.add(Tema.dato(cuentas.get(estado), estado.toString(),
					estado == Estado.LISTA ? "destacado" : "dato"));
		}
		filtro.addActionListener(evento -> intentar(() -> { }));
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.getSelectionModel().addListSelectionListener(
				evento -> prepararAvance());
		int[] anchos = {45, 120, 150, 210, 95, 125, 75};
		for (int i = 0; i < anchos.length; i++) {
			tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
		}
		tabla.getColumnModel().getColumn(5)
				.setCellRenderer(new PintorEstado());
		tabla.getColumnModel().getColumn(6)
				.setCellRenderer(Tema.importes());

		JButton nueva = Tema.estilo(new JButton("Nueva orden"), "principal");
		nueva.addActionListener(evento -> recibir());
		getRootPane().setDefaultButton(nueva);
		avanzar.addActionListener(evento -> avanzar());
		JPanel botones = new JPanel(new GridLayout(1, 0, 12, 0));
		botones.add(new JLabel("Elija una orden para cambiar su estado."));
		botones.add(avanzar);
		botones.add(nueva);

		JPanel lista = Tema.panel("tarjeta", new BorderLayout(0, 12), 16);
		JScrollPane panelTabla = new JScrollPane(tabla);
		panelTabla.setBorder(null);
		lista.add(filtro, BorderLayout.NORTH);
		lista.add(panelTabla, BorderLayout.CENTER);
		JPanel cuerpo = Tema.panel("fondo", new BorderLayout(0, 16), 18);
		cuerpo.add(datos, BorderLayout.NORTH);
		cuerpo.add(lista, BorderLayout.CENTER);
		cuerpo.add(botones, BorderLayout.SOUTH);
		add(Tema.cabecera("Taller de reparaciones",
				"Cada equipo, desde que entra hasta que se entrega",
				"llave.svg"), BorderLayout.NORTH);
		add(cuerpo, BorderLayout.CENTER);
		intentar(() -> { });
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(920, 680);
		setLocationRelativeTo(null);
	}

	// Ejecuta, informa si algo falla y vuelve a leer las órdenes
	private boolean intentar(Operacion operacion) {
		try {
			operacion.ejecutar();
			List<Orden> todas = servicio.listar();
			Object elegido = filtro.getSelectedItem();
			modelo.mostrar(todas.stream().filter(o ->
					!(elegido instanceof Estado) || o.estado() == elegido)
					.toList());
			cuentas.forEach((estado, cifra) -> cifra.setText(String.valueOf(
					todas.stream().filter(o -> o.estado() == estado)
							.count())));
			prepararAvance();
			return true;
		} catch (IllegalArgumentException | IllegalStateException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(),
					"Revise los datos", JOptionPane.WARNING_MESSAGE);
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this,
					"No se pudo completar la operación: " + e.getMessage(),
					"Base de datos", JOptionPane.ERROR_MESSAGE);
		}
		return false;
	}

	// El botón dice qué hará, y se apaga cuando no puede hacer nada
	private void prepararAvance() {
		int fila = tabla.getSelectedRow();
		boolean posible = fila >= 0
				&& modelo.orden(fila).estado() != Estado.ENTREGADA;
		avanzar.setEnabled(posible);
		avanzar.setText(posible ? "Pasar a: "
				+ modelo.orden(fila).estado().siguiente() : "Avanzar");
	}

	private void recibir() {
		JTextField cliente = new JTextField(24);
		JTextField equipo = new JTextField();
		JTextField falla = new JTextField();
		Object[] campos = {new Campo("Cliente", 'C', cliente),
				new Campo("Equipo", 'E', equipo),
				new Campo("Falla", 'F', falla)};
		boolean listo = false;
		while (!listo && confirmar(campos, "Nueva orden", cliente)) {
			listo = intentar(() -> servicio.recibir(cliente.getText(),
					equipo.getText(), falla.getText()));
		}
	}

	private void avanzar() {
		Orden orden = modelo.orden(tabla.getSelectedRow());
		if (!ServicioTaller.pideCosto(orden)) {
			intentar(() -> servicio.avanzar(orden, null));
			return;
		}
		JTextField costo = new JTextField(16);
		Object[] campos = {new Campo("Costo en dólares", 'C', costo)};
		boolean listo = false;
		while (!listo && confirmar(campos, "Reparación terminada", costo)) {
			listo = intentar(() -> servicio.avanzar(orden,
					importe(costo.getText())));
		}
	}

	private static BigDecimal importe(String texto) {
		try {
			return new BigDecimal(texto.trim().replace(',', '.'));
		} catch (NumberFormatException e) {
			return null;  // el servicio lo rechaza con su propio mensaje
		}
	}

	// El cuadro se abre con el cursor en el campo que se le indica
	private boolean confirmar(Object[] campos, String titulo,
			JComponent primero) {
		JOptionPane panel = new JOptionPane(campos,
				JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION) {
			@Override
			public void selectInitialValue() {
				super.selectInitialValue();  // Intro sigue siendo Aceptar
				primero.requestFocusInWindow();
			}
		};
		panel.createDialog(this, titulo).setVisible(true);
		return Integer.valueOf(JOptionPane.OK_OPTION)
				.equals(panel.getValue());
	}
}
