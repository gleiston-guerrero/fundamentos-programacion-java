module objetos {
	requires javafx.controls;
	requires javafx.fxml;

	exports objetos;
	opens objetos to javafx.fxml;  // permite asignar los campos @FXML
}
