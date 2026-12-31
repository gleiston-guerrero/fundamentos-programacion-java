public class ClasificacionRendimiento {
	
	public static String clasificarPromedio(double promedio) {
		if (promedio < 0 || promedio > 10) {
			return "Dato inválido";
		} else if (promedio >= 9) {
			return "Sobresaliente";
		} else if (promedio >= 7) {
			return "Aprobado";
		} else {
			return "Requiere refuerzo";
		}
	}
	
	public static void main(String[] args) {
		System.out.println("Caso 1 -> Esperado: Sobresaliente | Obtenido: "
		+ clasificarPromedio(9.4));
		System.out.println("Caso 2 -> Esperado: Aprobado | Obtenido: "
		+ clasificarPromedio(7.2));
		System.out.println("Caso 3 -> Esperado: Requiere refuerzo | Obtenido: "
		+ clasificarPromedio(5.8));
		System.out.println("Caso 4 -> Esperado: Dato inválido | Obtenido: "
		+ clasificarPromedio(12.0));
	}
}
