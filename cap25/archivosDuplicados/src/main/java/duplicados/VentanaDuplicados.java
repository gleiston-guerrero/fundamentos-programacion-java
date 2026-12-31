package duplicados;

import com.formdev.flatlaf.util.SystemFileChooser;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import tema.Tema;

public class VentanaDuplicados extends JFrame {
	private final JButton elegir =
			Tema.estilo(new JButton("Elegir carpeta"), "principal");
	private final JButton cancelar = new JButton("Cancelar");
	private final JProgressBar avance = new JProgressBar();
	private final JTextArea informe = new JTextArea(12, 48);
	private final JLabel repetidos = new JLabel("–");
	private final JLabel megas = new JLabel("–");
	private Busqueda busqueda;

	private class Busqueda extends SwingWorker<List<Grupo>, Void> {
		private final Path carpeta;

		Busqueda(Path carpeta) {
			this.carpeta = carpeta;
		}

		@Override
		protected List<Grupo> doInBackground() throws Exception {
			// Otro hilo: aquí no se toca ningún componente de la ventana
			return Buscador.buscar(carpeta, this::setProgress);
		}

		@Override
		protected void done() {  // de nuevo en el hilo de eventos
			ocupada(false);
			try {
				informar(carpeta, get());
			} catch (CancellationException e) {
				informe.setText("Búsqueda cancelada.");
			} catch (InterruptedException | ExecutionException e) {
				informe.setText("No se pudo completar: " + e.getCause());
			}
		}
	}

	public VentanaDuplicados() {
		super("Archivos duplicados");
		informe.setEditable(false);
		informe.setText("Elija una carpeta. No se borrará ningún archivo.");
		elegir.addActionListener(evento -> elegirCarpeta());
		cancelar.addActionListener(evento -> busqueda.cancel(true));
		getRootPane().setDefaultButton(elegir);

		JPanel acciones = new JPanel(new BorderLayout(12, 0));
		acciones.add(elegir, BorderLayout.WEST);
		acciones.add(avance, BorderLayout.CENTER);
		acciones.add(cancelar, BorderLayout.EAST);
		JPanel datos = new JPanel(new GridLayout(1, 2, 12, 0));
		datos.add(Tema.dato(megas, "MB recuperables", "destacado"));
		datos.add(Tema.dato(repetidos, "copias sobrantes", "dato"));
		JPanel lista = Tema.panel("tarjeta", new BorderLayout(), 16);
		JScrollPane panelInforme = new JScrollPane(informe);
		panelInforme.setBorder(null);
		lista.add(panelInforme);

		JPanel cuerpo = Tema.panel("fondo", new BorderLayout(0, 16), 18);
		cuerpo.add(acciones, BorderLayout.NORTH);
		cuerpo.add(lista, BorderLayout.CENTER);
		cuerpo.add(datos, BorderLayout.SOUTH);
		add(Tema.cabecera("Encuentre las copias",
				"Compara el contenido, no el nombre", "copias.svg"),
				BorderLayout.NORTH);
		add(cuerpo, BorderLayout.CENTER);
		ocupada(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
	}

	private void elegirCarpeta() {
		SystemFileChooser selector = new SystemFileChooser();
		selector.setFileSelectionMode(SystemFileChooser.DIRECTORIES_ONLY);
		if (selector.showOpenDialog(this)
				== SystemFileChooser.APPROVE_OPTION) {
			iniciar(selector.getSelectedFile().toPath());
		}
	}

	void iniciar(Path carpeta) {
		informe.setText("Buscando...");
		repetidos.setText("–");
		megas.setText("–");
		ocupada(true);
		busqueda = new Busqueda(carpeta);
		busqueda.addPropertyChangeListener(evento -> {
			if (evento.getPropertyName().equals("progress")) {
				avance.setValue((int) evento.getNewValue());
			}
		});
		busqueda.execute();
	}

	private void ocupada(boolean trabajando) {
		elegir.setEnabled(!trabajando);
		cancelar.setEnabled(trabajando);
		avance.setStringPainted(trabajando);  // muestra el porcentaje
		avance.setValue(0);
	}

	private void informar(Path carpeta, List<Grupo> grupos) {
		StringBuilder texto = new StringBuilder();
		int copias = 0;
		long bytes = 0;
		for (Grupo grupo : grupos) {
			copias += grupo.rutas().size() - 1;
			bytes += grupo.recuperables();
			texto.append(grupo.rutas().size()).append(" iguales:\n");
			for (Path ruta : grupo.rutas()) {
				texto.append("    ").append(carpeta.relativize(ruta))
						.append('\n');
			}
		}
		informe.setText(grupos.isEmpty() ? "No hay archivos repetidos."
				: texto.toString());
		informe.setCaretPosition(0);
		repetidos.setText(String.valueOf(copias));
		megas.setText(String.format("%,.1f", bytes / 1e6));
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Tema.aplicar(false);
			new VentanaDuplicados().setVisible(true);
		});
	}
}
