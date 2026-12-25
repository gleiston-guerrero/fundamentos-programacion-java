import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

public class ClientePedidos {
	public static void main(String[] args)
			throws IOException, InterruptedException {
		ServicioPedidos servicio = new ServicioPedidos(Map.of(
				1024, ServicioPedidos.Estado.EN_CAMINO,
				1025, ServicioPedidos.Estado.RECIBIDO));
		HttpServer servidor = servicio.iniciar(0);
		String base = "http://localhost:" + servidor.getAddress().getPort();
		HttpClient cliente = HttpClient.newHttpClient();
		try {
			for (String ruta : new String[] {"1024", "9999", "abc"}) {
				HttpRequest peticion = HttpRequest.newBuilder()
						.uri(URI.create(base + "/pedidos/" + ruta))
						.timeout(Duration.ofSeconds(5))  // límite de espera
						.GET().build();
				HttpResponse<String> respuesta = cliente.send(peticion,
						HttpResponse.BodyHandlers.ofString());
				System.out.println(ruta + " -> " + respuesta.statusCode()
						+ " " + respuesta.body());
			}
		} finally {
			servidor.stop(0);  // libera el puerto aunque algo falle
		}
	}
}
