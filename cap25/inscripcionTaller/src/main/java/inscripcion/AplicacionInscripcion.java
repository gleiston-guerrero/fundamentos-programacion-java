package inscripcion;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import tema.Tema;

public class AplicacionInscripcion extends Application {
	@Override
	public void start(Stage ventana) throws IOException {
		FXMLLoader cargador = new FXMLLoader(
				getClass().getResource("formulario.fxml"));
		ventana.setScene(Tema.escena(cargador.load()));
		ventana.setTitle("Inscripción en el taller");
		ventana.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
