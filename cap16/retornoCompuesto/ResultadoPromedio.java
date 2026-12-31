public class ResultadoPromedio {
	private final double promedio;
	private final int cantidad;
	private final boolean datosValidos;
	
	public ResultadoPromedio(double promedio, int cantidad, boolean datosValidos) {
		this.promedio = promedio;
		this.cantidad = cantidad;
		this.datosValidos = datosValidos;
	}
	
	public double getPromedio() { return promedio; }
	public int getCantidad() { return cantidad; }
	public boolean isDatosValidos() { return datosValidos; }
}
