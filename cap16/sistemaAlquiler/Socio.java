import java.util.Objects;

public class Socio {
	private final String documento;      // identifica a la persona
	private String correo;               // puede cambiar con el tiempo

	public Socio(String documento, String correo) {
		this.documento = Objects.requireNonNull(documento);
		this.correo = Objects.requireNonNull(correo);
	}

	public void cambiarCorreo(String nuevo) {
		correo = Objects.requireNonNull(nuevo);
	}

	@Override
	public boolean equals(Object otro) {
		// instanceof descarta null y, si acierta, declara la variable s
		return otro instanceof Socio s && documento.equals(s.documento);
	}

	@Override
	public int hashCode() {
		return documento.hashCode();     // el mismo dato que usa equals
	}

	@Override
	public String toString() {
		return "Socio " + documento + " <" + correo + ">";
	}
}
