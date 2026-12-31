public class InformeOcupacion extends Informe {
	private final int ocupados;
	private final int capacidad;

	public InformeOcupacion(String estacion, int ocupados, int capacidad) {
		super("Ocupación de " + estacion);
		this.ocupados = ocupados;
		this.capacidad = capacidad;
	}

	@Override
	protected String cuerpo() {
		return ocupados + " de " + capacidad + " anclajes ocupados";
	}

	public static void main(String[] args) {
		Informe informe = new InformeOcupacion("Parque", 7, 10);
		System.out.println(informe.generar());
	}
}
