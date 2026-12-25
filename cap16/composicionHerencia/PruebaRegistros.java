import java.util.List;

public class PruebaRegistros {
	public static void main(String[] args) {
		List<String> lote = List.of("B-01", "B-02", "B-03");

		RegistroHeredado heredado = new RegistroHeredado();
		heredado.addAll(lote);
		RegistroCompuesto compuesto = new RegistroCompuesto();
		compuesto.agregarTodos(lote);

		System.out.println("Con herencia: " + heredado.getIntentos());
		System.out.println("Con composición: " + compuesto.getIntentos());
	}
}
