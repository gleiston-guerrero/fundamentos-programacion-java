package calificaciones;

public class Calificacion {
	private int id;  // private: solo accesible desde la clase
	private String nombre;
	private double notaUno;
	private double notaDos;
	private double notaTres;
	
	public Calificacion() {
	}
	
	public Calificacion(int id, String nombre, double notaUno, double notaDos, double notaTres) {
		this.id = id;  // this.id: atributo; id: parámetro
		this.nombre = nombre;
		this.notaUno = notaUno;
		this.notaDos = notaDos;
		this.notaTres = notaTres;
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
	public String getEstado() {
		return calcularPromedio() >= 7.0 ? "Aprobado" : "Reprobado";
	}
}
