import com.google.gson.Gson;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;

import java.util.List;

public class PublicadorCalificacionesMqtt {
	public static void main(String[] args) throws Exception {
		String broker = "tcp://localhost:1883";  // puerto estándar MQTT
		String clientId = "publicador-calificaciones-java";
		String topic = "academico/calificaciones";
		EventoCalificacionRepository repository = obtenerRepository();
		List<EventoCalificacion> eventos = repository.obtenerEventos();
		MqttClient cliente = new MqttClient(broker, clientId);
		cliente.connect();
		Gson gson = new Gson();
		for (EventoCalificacion evento : eventos) {
			String payload = gson.toJson(evento);
			MqttMessage mensaje = new MqttMessage(payload.getBytes());
			mensaje.setQos(1);
			cliente.publish(topic, mensaje);
			System.out.println("Evento publicado: " + payload);
		}
		cliente.disconnect();
		cliente.close();
	}
	private static EventoCalificacionRepository obtenerRepository() {
		throw new UnsupportedOperationException("En una aplicación Spring real, este repositorio sería inyectado.");
	}
}
