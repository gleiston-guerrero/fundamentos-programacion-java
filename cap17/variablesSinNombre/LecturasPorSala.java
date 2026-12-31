void main() {
	List<String> lineas = List.of("A;21.5", "B;x", "A;22.1", "B;19.8");
	Map<String, List<Double>> porSala = new TreeMap<>();
	int rechazadas = 0;
	for (String linea : lineas) {
		String[] partes = linea.split(";");
		try {
			double grados = Double.parseDouble(partes[1]);
			porSala.computeIfAbsent(partes[0], _ -> new ArrayList<>())
				.add(grados);
		} catch (NumberFormatException _) {
			rechazadas++;    // basta con contarla
		}
	}
	IO.println(porSala);
	IO.println("Rechazadas: " + rechazadas);
}
