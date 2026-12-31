package objetos;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControladorMinutos {
	@FXML private TextField horas;
	@FXML private Label resultado;

	@FXML
	private void convertir() {
		try {
			int minutos = Integer.parseInt(horas.getText().trim()) * 60;
			resultado.setText(minutos + " minutos");
		} catch (NumberFormatException e) {
			resultado.setText("Escriba un número entero");
		}
	}
}
