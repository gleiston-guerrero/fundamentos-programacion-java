package tablero;

import java.util.List;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tablero.Tablero.Estado;
import tema.Tema;

public class VentanaTablero extends Application {
	private static final String ICONO = "M2 6h12v36H2z M18 6h12v24H18z"
			+ " M34 6h12v14H34z";
	private static final List<String> TITULOS =
			List.of("Pendiente", "En curso", "Terminada");
	private final Tablero tablero = new Tablero();
	private final HBox columnas = new HBox(16);
	private final TextField nueva = new TextField();
	private final Label aviso = Tema.estilo(new Label(), "aviso");

	@Override
	public void start(Stage ventana) {
		nueva.setPromptText("¿Qué hay que hacer?");
		HBox.setHgrow(nueva, Priority.ALWAYS);
		Button agregar = Tema.estilo(new Button("Agregar"), "principal");
		agregar.setDefaultButton(true);
		agregar.setOnAction(evento -> intentar(() -> {
			tablero.agregar(nueva.getText().trim());
			nueva.clear();
		}));
		for (String t : List.of("Dibujar las pantallas", "Escribir pruebas",
				"Preparar el instalador")) {
			tablero.agregar(t);
		}
		mostrar();
		HBox entrada = new HBox(12, nueva, agregar);
		entrada.setAlignment(Pos.CENTER);
		VBox cuerpo = new VBox(10, entrada, aviso, columnas);
		cuerpo.setPadding(new Insets(20));
		BorderPane raiz = new BorderPane(cuerpo);
		raiz.setTop(Tema.cabecera("Tablero del equipo",
				"Arrastre las tareas o muévalas con las flechas", ICONO));
		Scene escena = Tema.escena(raiz);
		escena.getStylesheets().add(
				getClass().getResource("tablero.css").toExternalForm());
		ventana.setTitle("Tablero de tareas");
		ventana.setScene(escena);
		ventana.show();
	}

	// Ejecuta un cambio en el modelo y muestra el resultado o el motivo
	private void intentar(Runnable cambio) {
		try {
			cambio.run();
			aviso.setText("");
		} catch (IllegalArgumentException | IllegalStateException e) {
			aviso.setText(e.getMessage());
		}
		mostrar();
	}

	private void mostrar() {
		columnas.getChildren().clear();
		for (Estado estado : Estado.values()) {
			columnas.getChildren().add(columna(estado));
		}
	}

	private VBox columna(Estado estado) {
		List<String> tareas = tablero.tareas(estado);
		String cuenta = "  " + tareas.size() + (estado == Estado.EN_CURSO
				? " de " + Tablero.LIMITE_EN_CURSO : "");
		VBox columna = Tema.estilo(new VBox(10, Tema.estilo(
				new Label(TITULOS.get(estado.ordinal()) + cuenta),
				"etiqueta")), "columna");
		for (String tarea : tareas) {
			columna.getChildren().add(ficha(tarea, estado));
		}
		columna.setOnDragOver(evento -> {
			if (evento.getDragboard().hasString()
					&& tablero.admite(estado)) {
				evento.acceptTransferModes(TransferMode.MOVE);
			}
		});
		columna.setOnDragEntered(e -> columna.getStyleClass().add("sobre"));
		columna.setOnDragExited(
				e -> columna.getStyleClass().remove("sobre"));
		columna.setOnDragDropped(evento -> {
			String tarea = evento.getDragboard().getString();
			evento.setDropCompleted(true);
			intentar(() -> tablero.mover(tarea, estado));
		});
		return columna;
	}

	private Label ficha(String tarea, Estado estado) {
		Label ficha = Tema.estilo(new Label(tarea), "ficha");
		ficha.getStyleClass().add(estado.name().toLowerCase());
		ficha.setFocusTraversable(true);  // se alcanza con el tabulador
		ficha.setOnDragDetected(evento -> {
			ClipboardContent contenido = new ClipboardContent();
			contenido.putString(tarea);
			ficha.startDragAndDrop(TransferMode.MOVE).setContent(contenido);
			evento.consume();
		});
		ficha.setOnKeyPressed(evento -> {
			int paso = evento.getCode() == KeyCode.RIGHT ? 1
					: evento.getCode() == KeyCode.LEFT ? -1 : 0;
			int destino = estado.ordinal() + paso;
			if (paso != 0) {
				evento.consume();  // la flecha no debe cambiar de ficha
			}
			if (paso != 0 && destino >= 0 && destino < TITULOS.size()) {
				intentar(() -> tablero.mover(tarea,
						Estado.values()[destino]));
				enfocar(tarea);
			}
		});
		return ficha;
	}

	// La ficha se volvió a crear al moverla y perdió el foco del teclado
	private void enfocar(String tarea) {
		for (Node nodo : columnas.lookupAll(".ficha")) {
			if (((Label) nodo).getText().equals(tarea)) {
				nodo.requestFocus();
			}
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
