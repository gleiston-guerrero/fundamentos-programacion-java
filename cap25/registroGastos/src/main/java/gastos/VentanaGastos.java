package gastos;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;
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
import javax.swing.JToggleButton;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import tema.Campo;
import tema.Tema;

public class VentanaGastos extends JFrame {
	private static final String[] CATEGORIAS =
			{"Alimentación", "Transporte", "Vivienda", "Ocio"};
	private final Path archivo;
	private final TablaGastos modelo = new TablaGastos();
	private final JTable tabla = new JTable(modelo);
	private final TableRowSorter<TablaGastos> orden =
			new TableRowSorter<>(modelo);
	private final JTextField filtro = new JTextField();
	private final JLabel total = new JLabel();
	private final JLabel cantidad = new JLabel();

	public VentanaGastos(Path archivo) throws IOException {
		super("Registro de gastos");
		this.archivo = archivo;
		if (Files.exists(archivo)) {
			for (String linea : Files.readAllLines(archivo)) {
				modelo.agregar(Gasto.deLinea(linea));
			}
		}
		tabla.setRowSorter(orden);
		tabla.getColumnModel().getColumn(2)
				.setCellRenderer(Tema.importes());
		orden.addRowSorterListener(evento -> sumarVisibles());
		filtro.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,
				"Buscar por cualquier columna");
		filtro.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) { filtrar(); }
			@Override
			public void removeUpdate(DocumentEvent e) { filtrar(); }
			@Override
			public void changedUpdate(DocumentEvent e) { filtrar(); }
		});

		JPanel datos = new JPanel(new GridLayout(1, 2, 12, 0));
		datos.add(Tema.dato(total, "dólares en la lista", "destacado"));
		datos.add(Tema.dato(cantidad, "gastos en la lista", "dato"));
		JPanel lista = Tema.panel("tarjeta", new BorderLayout(0, 12), 16);
		JScrollPane panelTabla = new JScrollPane(tabla);
		panelTabla.setBorder(null);
		lista.add(filtro, BorderLayout.NORTH);
		lista.add(panelTabla, BorderLayout.CENTER);

		JPanel cuerpo = Tema.panel("fondo", new BorderLayout(0, 16), 18);
		cuerpo.add(datos, BorderLayout.NORTH);
		cuerpo.add(lista, BorderLayout.CENTER);
		cuerpo.add(botones(), BorderLayout.SOUTH);
		add(Tema.cabecera("¿En qué se va el dinero?",
				"Anote cada gasto y consulte el total", "cartera.svg"),
				BorderLayout.NORTH);
		add(cuerpo, BorderLayout.CENTER);
		sumarVisibles();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(680, 660);
		setLocationRelativeTo(null);
	}

	private JPanel botones() {
		JToggleButton oscuro = new JToggleButton("Tema oscuro");
		oscuro.addActionListener(e -> Tema.aplicar(oscuro.isSelected()));
		JButton eliminar = new JButton("Eliminar");
		eliminar.addActionListener(evento -> eliminar());
		JButton agregar = Tema.estilo(new JButton("Agregar"), "principal");
		agregar.addActionListener(evento -> agregar());
		getRootPane().setDefaultButton(agregar);
		JPanel derecha = new JPanel(new GridLayout(1, 2, 12, 0));
		derecha.add(eliminar);
		derecha.add(agregar);
		JPanel panel = new JPanel(new BorderLayout());
		panel.add(oscuro, BorderLayout.WEST);
		panel.add(derecha, BorderLayout.EAST);
		return panel;
	}

	private void filtrar() {
		// quote: el texto se busca tal cual, no como expresión regular
		orden.setRowFilter(RowFilter.regexFilter(
				"(?i)" + Pattern.quote(filtro.getText().trim())));
	}

	private void sumarVisibles() {
		BigDecimal suma = BigDecimal.ZERO;
		for (int i = 0; i < tabla.getRowCount(); i++) {
			int fila = tabla.convertRowIndexToModel(i);
			suma = suma.add(modelo.gasto(fila).importe());
		}
		total.setText(String.format("%,.2f", suma));
		cantidad.setText(String.valueOf(tabla.getRowCount()));
	}

	private void agregar() {
		JTextField fecha = new JTextField(LocalDate.now().toString(), 22);
		JComboBox<String> categoria = new JComboBox<>(CATEGORIAS);
		JTextField importe = new JTextField();
		JTextField detalle = new JTextField();
		Campo campoFecha = new Campo("Fecha (AAAA-MM-DD)", 'F', fecha);
		Campo campoImporte = new Campo("Importe", 'I', importe);
		Object[] campos = {campoFecha,
				new Campo("Categoría", 'C', categoria), campoImporte,
				new Campo("Detalle", 'D', detalle)};
		// El diálogo se repite, con lo ya escrito, hasta acertar o cancelar
		JComponent primero = fecha;
		while (confirmar(campos, "Nuevo gasto", primero)) {
			campoFecha.sinError();
			campoImporte.sinError();
			try {
				modelo.agregar(new Gasto(LocalDate.parse(fecha.getText()),
						(String) categoria.getSelectedItem(),
						new BigDecimal(importe.getText().replace(',', '.')),
						detalle.getText()));
				guardar();
				return;
			} catch (DateTimeParseException e) {
				campoFecha.error("Use la forma 2027-03-15.");
				primero = fecha;
			} catch (IllegalArgumentException e) {
				campoImporte.error("Positivo, con dos decimales.");
				primero = importe;
			}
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

	private void eliminar() {
		int visible = tabla.getSelectedRow();
		if (visible >= 0) {
			// La fila que se ve y la del modelo difieren al ordenar
			modelo.eliminar(tabla.convertRowIndexToModel(visible));
			guardar();
		}
	}

	private void guardar() {
		try {
			Files.write(archivo,
					modelo.todos().stream().map(Gasto::aLinea).toList());
		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "No se pudo guardar: "
					+ e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Tema.aplicar(false);
			try {
				new VentanaGastos(Path.of("gastos.csv")).setVisible(true);
			} catch (IOException | RuntimeException e) {
				JOptionPane.showMessageDialog(null,
						"No se pudo leer gastos.csv: " + e.getMessage());
			}
		});
	}
}
