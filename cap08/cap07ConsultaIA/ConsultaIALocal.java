import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaIALocal {
	static String escaparJson(String texto) {
		return texto.replace("\\", "\\\\")  // la \ va primero
		            .replace("\"", "\\\"")
		            .replace("\n", "\\n");
	}
	// send() detiene el programa hasta que llega la respuesta
	public static void main(String[] args) throws Exception {
		String modelo = System.getenv("MODELO_IA");
		String pregunta = "¿En qué se diferencian los tipos \"int\" y \"double\"?";
		String cuerpo = """
			{"model": "%s",
			 "messages": [{"role": "user", "content": "%s"}]}
			""".formatted(modelo, escaparJson(pregunta));
		HttpRequest solicitud = HttpRequest.newBuilder()
			.uri(URI.create("http://localhost:11434/v1/chat/completions"))
			.header("Content-Type", "application/json")
			.POST(HttpRequest.BodyPublishers.ofString(cuerpo))
			.build();
		HttpResponse<String> respuesta = HttpClient.newHttpClient()
			.send(solicitud, HttpResponse.BodyHandlers.ofString());
		System.out.println(respuesta.body());
	}
}
