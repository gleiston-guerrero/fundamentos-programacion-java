package objetos;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AplicacionMinutos extends Application {
	@Override
	public void start(Stage ventana) throws IOException {
		FXMLLoader cargador = new FXMLLoader(
				getClass().getResource("minutos.fxml"));
		ventana.setScene(new Scene(cargador.load()));
		ventana.setTitle("De horas a minutos");
		ventana.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
