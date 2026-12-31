package inscripcion;

import inscripcion.Solicitud.Campo;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ControladorFormulario {
	private record Entrada(Control control, Label aviso) {}

	@FXML private TextField nombre;
	@FXML private TextField correo;
	@FXML private DatePicker nacimiento;
	@FXML private ComboBox<String> modalidad;
	@FXML private CheckBox normas;
	@FXML private Label avisoNombre;
	@FXML private Label avisoCorreo;
	@FXML private Label avisoNacimiento;
	@FXML private Label avisoModalidad;
	@FXML private Label avisoNormas;
	private Map<Campo, Entrada> entradas;

	// JavaFX lo invoca cuando ya asignó los campos marcados con @FXML
	@FXML
	private void initialize() {
		modalidad.getItems().setAll(List.of("Presencial", "En línea"));
		nacimiento.setEditable(false);  // la fecha solo se elige
		entradas = Map.of(
				Campo.NOMBRE, new Entrada(nombre, avisoNombre),
				Campo.CORREO, new Entrada(correo, avisoCorreo),
				Campo.NACIMIENTO, new Entrada(nacimiento, avisoNacimiento),
				Campo.MODALIDAD, new Entrada(modalidad, avisoModalidad),
				Campo.NORMAS, new Entrada(normas, avisoNormas));
	}

	@FXML
	private void enviar() {
		Solicitud solicitud = new Solicitud(nombre.getText(),
				correo.getText(), nacimiento.getValue(),
				modalidad.getValue(), normas.isSelected());
		Map<Campo, String> errores = solicitud.errores(LocalDate.now());
		mostrar(errores);
		if (errores.isEmpty()) {
			Alert confirmacion = new Alert(Alert.AlertType.INFORMATION,
					"Inscripción registrada: " + solicitud.nombre());
			confirmacion.setHeaderText(null);
			confirmacion.showAndWait();
			limpiar();
		}
	}

	private void mostrar(Map<Campo, String> errores) {
		entradas.forEach((campo, entrada) -> {
			entrada.aviso().setText(errores.getOrDefault(campo, ""));
			entrada.control().getStyleClass().remove("erroneo");
			if (errores.containsKey(campo)) {
				entrada.control().getStyleClass().add("erroneo");
			}
		});
		// EnumMap conserva el orden de la pantalla: foco en el primer error
		errores.keySet().stream().findFirst()
				.ifPresent(c -> entradas.get(c).control().requestFocus());
	}

	private void limpiar() {
		nombre.clear();
		correo.clear();
		nacimiento.setValue(null);
		modalidad.setValue(null);
		normas.setSelected(false);
		mostrar(Map.of());
		nombre.requestFocus();
	}
}
