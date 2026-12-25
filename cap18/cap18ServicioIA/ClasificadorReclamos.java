public class ClasificadorReclamos {
	private final ServicioIA servicio;
	public ClasificadorReclamos(ServicioIA servicio) {
		this.servicio = servicio;
	}
	public String clasificar(String reclamo) throws Exception {
		String instruccion = "Clasifica el siguiente reclamo como facturación, "
			+ "servicio técnico o atención al cliente. Responde solo "
			+ "con la categoría: " + reclamo;
		return servicio.consultar(instruccion).trim().toLowerCase();
	}
}
