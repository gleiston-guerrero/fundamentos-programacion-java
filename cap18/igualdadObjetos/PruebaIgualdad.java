import java.util.HashSet;
import java.util.Set;

public class PruebaIgualdad {
	public static void main(String[] args) {
		Socio a = new Socio("0912", "ana@correo.ec");
		Socio b = new Socio("0912", "ana.t@correo.ec");
		Socio c = a;                     // otra variable, el mismo objeto

		System.out.println("a == b: " + (a == b));
		System.out.println("a == c: " + (a == c));
		System.out.println("a.equals(b): " + a.equals(b));

		Set<Socio> socios = new HashSet<>();
		socios.add(a);
		System.out.println("¿Se añade b? " + socios.add(b));
		System.out.println(socios);
	}
}
