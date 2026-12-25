import java.util.Collection;
import java.util.HashSet;

// Diseño frágil: depende de cómo funciona HashSet por dentro
public class RegistroHeredado extends HashSet<String> {
	private int intentos = 0;

	@Override
	public boolean add(String codigo) {
		intentos++;
		return super.add(codigo);
	}

	@Override
	public boolean addAll(Collection<? extends String> codigos) {
		intentos += codigos.size();
		return super.addAll(codigos);    // por dentro, llama a add
	}

	public int getIntentos() { return intentos; }
}
