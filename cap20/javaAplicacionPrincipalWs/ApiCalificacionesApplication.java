package calificaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // activa la configuración automática
public class ApiCalificacionesApplication {
	public static void main(String[] args) {
		// run crea el contexto de Spring y arranca el servidor web
		SpringApplication.run(ApiCalificacionesApplication.class, args);
	}
}
