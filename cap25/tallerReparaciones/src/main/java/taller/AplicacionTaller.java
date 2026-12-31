package taller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import tema.Tema;

public class AplicacionTaller {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Tema.aplicar(false);
			try {
				// ~ es la carpeta personal de quien usa el programa
				Connection conexion = DriverManager.getConnection(
						"jdbc:h2:file:~/taller/ordenes");
				ServicioTaller servicio = new ServicioTaller(
						new OrdenDAOH2(conexion));
				new VentanaTaller(servicio).setVisible(true);
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(null, "No se pudieron abrir"
						+ " las órdenes. ¿Está ya abierto el programa?",
						"Taller de reparaciones", JOptionPane.ERROR_MESSAGE);
			}
		});
	}
}
