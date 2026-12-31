package reservas;

import java.time.LocalTime;
import java.util.List;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import tema.Tema;

// Dibuja el día como una regla vertical: a más minutos, más altura
public class VistaAgenda extends Pane {
	static final int APERTURA = 8;
	static final int CIERRE = 18;
	private static final double ALTO_HORA = 44;
	private static final double MARGEN = 56;
	private static final double ANCHO = 420;

	public VistaAgenda() {
		setPrefSize(ANCHO, (CIERRE - APERTURA) * ALTO_HORA + 20);
	}

	static double altura(LocalTime hora) {
		double horas = hora.getHour() + hora.getMinute() / 60.0;
		return 10 + (horas - APERTURA) * ALTO_HORA;
	}

	public void mostrar(List<Reserva> reservas) {
		getChildren().clear();
		for (int h = APERTURA; h <= CIERRE; h++) {
			double y = altura(LocalTime.of(h, 0));
			Label hora = Tema.estilo(
					new Label(LocalTime.of(h, 0).toString()), "leyenda");
			hora.relocate(0, y - 10);
			getChildren().addAll(hora, Tema.estilo(
					new Line(MARGEN, y, ANCHO, y), "hora"));
		}
		for (Reserva r : reservas) {
			Label bloque = Tema.estilo(new Label(r.inicio() + " a "
					+ r.fin() + "  " + r.responsable()), "reserva");
			double y = altura(r.inicio());
			bloque.relocate(MARGEN + 6, y + 1);
			bloque.setMinHeight(0);
			bloque.setPrefSize(ANCHO - MARGEN - 12,
					altura(r.fin()) - y - 2);
			getChildren().add(bloque);
		}
	}
}
