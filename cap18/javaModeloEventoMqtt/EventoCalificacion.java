public class EventoCalificacion {
	private String eventId;
	private int id;
	private String nombre;
	private double notaUno;
	private double notaDos;
	private double notaTres;
	public EventoCalificacion() {
	}
	public EventoCalificacion(String eventId, int id, String nombre, double notaUno, double notaDos, double notaTres) {
		this.eventId = eventId;
		this.id = id;
		this.nombre = nombre;
		this.notaUno = notaUno;
		this.notaDos = notaDos;
		this.notaTres = notaTres;
	}
	public String getEventId() {
		return eventId;
	}
	public void setEventId(String eventId) {
		this.eventId = eventId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getNotaUno() {
		return notaUno;
	}
	public void setNotaUno(double notaUno) {
		this.notaUno = notaUno;
	}
	public double getNotaDos() {
		return notaDos;
	}
	public void setNotaDos(double notaDos) {
		this.notaDos = notaDos;
	}
	public double getNotaTres() {
		return notaTres;
	}
	public void setNotaTres(double notaTres) {
		this.notaTres = notaTres;
	}
	public double calcularPromedio() {
		return (notaUno + notaDos + notaTres) / 3.0;
	}
}
