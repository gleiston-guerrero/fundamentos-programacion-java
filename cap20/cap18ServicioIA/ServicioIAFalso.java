public class ServicioIAFalso implements ServicioIA {  // cumple la interfaz
	@Override   // el compilador verifica la firma
	public String consultar(String instruccion) {
		return "facturación";
	}
}
