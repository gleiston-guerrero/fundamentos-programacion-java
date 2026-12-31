package ahorro;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tema.Tema;

public class VentanaAhorro extends Application {
	private static final String ICONO = "M2 30h8v12H2z M14 22h8v20h-8z"
			+ " M26 13h8v29h-8z M38 3h8v39h-8z";
	private final Slider aporte = new Slider(10, 500, 100);
	private final Slider tasa = new Slider(0, 12, 5);
	private final Slider anios = new Slider(1, 30, 10);
	private final Label total = new Label();
	private final Label propio = new Label();
	private final Label interes = new Label();
	private final XYChart.Series<Number, Number> saldo =
			new XYChart.Series<>();
	private final XYChart.Series<Number, Number> aportado =
			new XYChart.Series<>();

	@Override
	public void start(Stage ventana) {
		VBox controles = Tema.estilo(new VBox(26,
				control("Aporte mensual", aporte, "%.0f dólares", 10),
				control("Interés anual", tasa, "%.1f %%", 0.5),
				control("Duración", anios, "%.0f años", 1)), "tarjeta");
		controles.setPrefWidth(270);

		HBox datos = new HBox(12,
				Tema.dato(total, "saldo final", "destacado"),
				Tema.dato(propio, "aportado", "dato"),
				Tema.dato(interes, "intereses", "dato"));
		datos.getChildren().forEach(d -> HBox.setHgrow(d, Priority.ALWAYS));
		VBox resultado = new VBox(16, datos,
				Tema.estilo(new VBox(grafico()), "tarjeta"));

		HBox cuerpo = new HBox(18, controles, resultado);
		cuerpo.setPadding(new Insets(20));
		BorderPane raiz = new BorderPane(cuerpo);
		raiz.setTop(Tema.cabecera("Su plan de ahorro",
				"Mueva los controles y observe el resultado", ICONO));
		actualizar();
		ventana.setTitle("Plan de ahorro");
		ventana.setScene(Tema.escena(raiz));
		ventana.show();
	}

	private AreaChart<Number, Number> grafico() {
		NumberAxis ejeAnios = new NumberAxis();
		ejeAnios.setLabel("Años");
		NumberAxis ejeDolares = new NumberAxis();
		ejeDolares.setLabel("Dólares");
		AreaChart<Number, Number> grafico =
				new AreaChart<>(ejeAnios, ejeDolares);
		grafico.setAnimated(false);
		grafico.setCreateSymbols(false);
		grafico.setPrefSize(560, 320);
		saldo.setName("Intereses");
		aportado.setName("Aportado");
		// La segunda serie se dibuja encima de la primera
		grafico.getData().add(saldo);
		grafico.getData().add(aportado);
		return grafico;
	}

	private VBox control(String texto, Slider control, String formato,
			double paso) {
		Label nombre = Tema.estilo(new Label(texto), "etiqueta");
		nombre.setLabelFor(control);
		control.setBlockIncrement(paso);  // avance con las flechas
		control.setMajorTickUnit(paso);
		control.setMinorTickCount(0);
		control.setSnapToTicks(true);
		Label valor = Tema.estilo(new Label(), "valor");
		// El texto sigue al control sin escribir un manejador de eventos
		valor.textProperty().bind(
				Bindings.format(formato, control.valueProperty()));
		control.valueProperty().addListener(
				(propiedad, anterior, nuevo) -> actualizar());
		return new VBox(6, nombre, valor, control);
	}

	private void actualizar() {
		PlanAhorro plan = new PlanAhorro(aporte.getValue(),
				tasa.getValue(), (int) Math.round(anios.getValue()));
		double[] saldos = plan.saldos();
		saldo.getData().clear();
		aportado.getData().clear();
		for (int i = 0; i < saldos.length; i++) {
			saldo.getData().add(new XYChart.Data<>(i, saldos[i]));
			aportado.getData().add(
					new XYChart.Data<>(i, plan.aportado(i)));
		}
		double alcanzado = saldos[plan.anios()];
		double puesto = plan.aportado(plan.anios());
		total.setText(String.format("%,.0f", alcanzado));
		propio.setText(String.format("%,.0f", puesto));
		interes.setText(String.format("%,.0f", alcanzado - puesto));
	}

	public static void main(String[] args) {
		launch(args);
	}
}
