package calificaciones;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service  // componente con la lógica de negocio
public class CalificacionService {
	private final CalificacionRepository repository;
	// Spring inyecta el repositorio al crear el servicio
	public CalificacionService(CalificacionRepository repository) {
		this.repository = repository;
	}
	
	public List<Calificacion> listarCalificaciones() {
		return repository.obtenerTodas();
	}
	
	public Map<String, Object> obtenerResumen() {
		List<Calificacion> lista = repository.obtenerTodas();
		double suma = 0.0;
		for (Calificacion c : lista) {
			suma += c.calcularPromedio();
		}
		
		double promedioGeneral = lista.isEmpty() ? 0.0 : suma / lista.size();
		// Math.round(x * 100.0) / 100.0 deja dos decimales
		Map<String, Object> resumen = new HashMap<>();  // Object: int o double
		resumen.put("cantidad", lista.size());
		resumen.put("promedioGeneral", Math.round(promedioGeneral * 100.0) / 100.0);
		return resumen;
	}
}
