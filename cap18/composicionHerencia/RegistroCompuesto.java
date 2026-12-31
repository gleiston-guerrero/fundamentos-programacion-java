import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

// Diseño sólido: tiene un conjunto y ofrece solo lo que necesita
public class RegistroCompuesto {
	private final Set<String> codigos = new HashSet<>();
	private int intentos = 0;

	public boolean agregar(String codigo) {
		intentos++;
		return codigos.add(codigo);
	}

	public void agregarTodos(Collection<String> nuevos) {
		for (String codigo : nuevos) {
			agregar(codigo);
		}
	}

	public int getIntentos() { return intentos; }
	public int cantidad() { return codigos.size(); }
}
