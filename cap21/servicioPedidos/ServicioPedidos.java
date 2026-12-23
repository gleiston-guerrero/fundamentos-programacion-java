import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class ServicioPedidos {
	enum Estado { RECIBIDO, EN_CAMINO, ENTREGADO }
	record Respuesta(int codigo, String json) {}
	private static final String RUTA = "/pedidos/";
	private final Map<Integer, Estado> pedidos;

	ServicioPedidos(Map<Integer, Estado> pedidos) {
		this.pedidos = Map.copyOf(pedidos);
	}

	// Regla del servicio: no depende de la red y puede probarse sola
	Respuesta consultar(String metodo, String ruta) {
		if (!metodo.equals("GET")) {
			return new Respuesta(405, "{\"error\":\"solo se admite GET\"}");
		}
		String texto = ruta.substring(RUTA.length());
		if (!texto.matches("[0-9]{1,9}")) {
			return new Respuesta(400, "{\"error\":\"número no válido\"}");
		}
		int numero = Integer.parseInt(texto);
		Estado estado = pedidos.get(numero);
		if (estado == null) {
			return new Respuesta(404, "{\"error\":\"pedido inexistente\"}");
		}
		return new Respuesta(200, "{\"numero\":" + numero
				+ ",\"estado\":\"" + estado + "\"}");
	}

	// Con el puerto 0, el sistema operativo asigna uno libre
	HttpServer iniciar(int puerto) throws IOException {
		HttpServer servidor = HttpServer.create(
				new InetSocketAddress("localhost", puerto), 0);
		servidor.createContext(RUTA, this::atender);
		servidor.start();
		return servidor;
	}

	private void atender(HttpExchange http) throws IOException {
		try (http) {
			Respuesta r = consultar(http.getRequestMethod(),
					http.getRequestURI().getPath());
			byte[] cuerpo = r.json().getBytes(StandardCharsets.UTF_8);
			http.getResponseHeaders().set("Content-Type", "application/json");
			http.sendResponseHeaders(r.codigo(), cuerpo.length);
			http.getResponseBody().write(cuerpo);
		}
	}
}
