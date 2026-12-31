package tema;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;

// Piezas con la identidad visual común; los colores están en tema.css
public final class Tema {
	private Tema() {}

	public static Scene escena(Parent raiz) {
		Scene escena = new Scene(raiz);
		escena.getStylesheets().add(
				Tema.class.getResource("tema.css").toExternalForm());
		return escena;
	}

	public static <T extends Node> T estilo(T pieza, String clase) {
		pieza.getStyleClass().add(clase);
		return pieza;
	}

	// El icono se dibuja con la notación de trazados de SVG
	public static HBox cabecera(String titulo, String lema, String icono) {
		SVGPath dibujo = new SVGPath();
		dibujo.setContent(icono);
		dibujo.setFill(Color.web("#F28C28"));
		VBox textos = new VBox(2, estilo(new Label(titulo), "titulo"),
				estilo(new Label(lema), "lema"));
		HBox caja = estilo(new HBox(18, dibujo, textos), "cabecera");
		caja.setAlignment(Pos.CENTER_LEFT);
		return caja;
	}

	// Una cifra grande con su leyenda debajo
	public static VBox dato(Label cifra, String leyenda, String clase) {
		return estilo(new VBox(estilo(cifra, "cifra"),
				estilo(new Label(leyenda), "leyenda")), clase);
	}
}
