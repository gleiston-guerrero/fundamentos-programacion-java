package reservas;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tema.Tema;

public class VentanaReservas extends Application {
	private static final String ICONO = "M6 8h36v34H6z M12 18v18h24V18z"
			+ " M13 3h5v9h-5z M30 3h5v9h-5z M17 23h6v5h-6z";
	private final ComboBox<String> sala = new ComboBox<>();
	private final DatePicker fecha = new DatePicker(LocalDate.now());
	private final ComboBox<LocalTime> inicio = new ComboBox<>();
	private final ComboBox<LocalTime> fin = new ComboBox<>();
	private final TextField responsable = new TextField();
	private final Label aviso = Tema.estilo(new Label(), "aviso");
	private final Label titulo = Tema.estilo(new Label(), "valor");
	private final VistaAgenda agenda = new VistaAgenda();
	private ServicioReservas servicio;

	@Override
	public void init() throws IOException {
		servicio = new ServicioReservas(
				new RepositorioArchivo(Path.of("reservas.csv")));
	}

	@Override
	public void start(Stage ventana) {
		sala.getItems().setAll("Azul", "Verde", "Roja");
		sala.setValue("Azul");
		fecha.setEditable(false);
		inicio.getItems().setAll(horas());
		inicio.setValue(LocalTime.of(9, 0));
		fin.getItems().setAll(horas());
		fin.setValue(LocalTime.of(10, 0));
		sala.setOnAction(evento -> actualizar());
		fecha.setOnAction(evento -> actualizar());
		Button reservar = Tema.estilo(new Button("Reservar"), "principal");
		reservar.setDefaultButton(true);
		reservar.setMaxWidth(Double.MAX_VALUE);
		reservar.setOnAction(evento -> reservar());
		aviso.setWrapText(true);
		aviso.setMinHeight(36);

		VBox formulario = Tema.estilo(new VBox(14, campo("Sala", sala),
				campo("Fecha", fecha),
				new HBox(12, campo("Desde", inicio), campo("Hasta", fin)),
				campo("Responsable", responsable), aviso, reservar),
				"tarjeta");
		formulario.setPrefWidth(290);
		VBox dia = Tema.estilo(new VBox(14, titulo, agenda), "tarjeta");
		HBox cuerpo = new HBox(18, formulario, dia);
		cuerpo.setPadding(new Insets(20));
		BorderPane raiz = new BorderPane(cuerpo);
		raiz.setTop(Tema.cabecera("Reserva de salas",
				"Vea los huecos libres antes de elegir la hora", ICONO));
		actualizar();
		Scene escena = Tema.escena(raiz);
		escena.getStylesheets().add(
				getClass().getResource("agenda.css").toExternalForm());
		ventana.setTitle("Reserva de salas");
		ventana.setScene(escena);
		ventana.show();
	}

	private static List<LocalTime> horas() {
		List<LocalTime> horas = new ArrayList<>();
		LocalTime cierre = LocalTime.of(VistaAgenda.CIERRE, 0);
		for (LocalTime h = LocalTime.of(VistaAgenda.APERTURA, 0);
				!h.isAfter(cierre); h = h.plusMinutes(15)) {
			horas.add(h);
		}
		return horas;
	}

	private static VBox campo(String texto, Control control) {
		Label etiqueta = Tema.estilo(new Label(texto), "etiqueta");
		etiqueta.setLabelFor(control);
		control.setMaxWidth(Double.MAX_VALUE);
		VBox campo = new VBox(4, etiqueta, control);
		HBox.setHgrow(campo, Priority.ALWAYS);
		return campo;
	}

	private void reservar() {
		try {
			servicio.reservar(new Reserva(sala.getValue(),
					fecha.getValue(), inicio.getValue(), fin.getValue(),
					responsable.getText().trim()));
			actualizar();
		} catch (IllegalArgumentException | IllegalStateException e) {
			aviso.setText(e.getMessage());
		} catch (IOException e) {
			aviso.setText("No se pudo guardar: " + e.getMessage());
		}
	}

	private void actualizar() {
		aviso.setText("");
		titulo.setText("Sala " + sala.getValue() + ", "
				+ fecha.getValue());
		agenda.mostrar(servicio.agenda(sala.getValue(), fecha.getValue()));
	}

	public static void main(String[] args) {
		launch(args);
	}
}
