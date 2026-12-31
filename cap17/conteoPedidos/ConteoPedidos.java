import java.util.LinkedHashMap;
import java.util.Map;

public class ConteoPedidos {
	static Map<String, Integer> sumarPlatos(String[] platos, int[] cantidades) {
		Map<String, Integer> total = new LinkedHashMap<>();
		for (int i = 0; i < platos.length; i++) {
			int anterior = total.getOrDefault(platos[i], 0);  // 0 si aún no está
			total.put(platos[i], anterior + cantidades[i]);
		}
		return total;
	}

	public static void main(String[] args) {
		String[] platos = {"Sopa", "Arroz", "Sopa", "Jugo", "Arroz"};
		int[] cantidades = {2, 1, 3, 4, 2};
		Map<String, Integer> total = sumarPlatos(platos, cantidades);

		for (Map.Entry<String, Integer> par : total.entrySet()) {
			System.out.println(par.getKey() + ": " + par.getValue());
		}
		System.out.println("Postre: " + total.get("Postre"));
		System.out.println("¿Hay postre?: " + total.containsKey("Postre"));
	}
}
