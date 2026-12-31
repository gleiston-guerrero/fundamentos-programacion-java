package calificaciones;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController  // las respuestas se convierten a JSON
public class CalificacionController {
	private final CalificacionService service;
	
	public CalificacionController(CalificacionService service) {
		this.service = service;
	}
	
	@GetMapping("/api/calificaciones")
	public List<Calificacion> obtenerCalificaciones() {
		return service.listarCalificaciones();
	}
	
	@GetMapping("/api/calificaciones/resumen")
	public Map<String, Object> obtenerResumen() {
		return service.obtenerResumen();
	}
}
