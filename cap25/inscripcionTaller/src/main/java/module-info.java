module inscripcion {
	requires javafx.controls;
	requires javafx.fxml;
	exports inscripcion;
	opens inscripcion to javafx.fxml;  // permite asignar los campos @FXML
}
