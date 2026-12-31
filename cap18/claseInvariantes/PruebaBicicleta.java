public class PruebaBicicleta {
	public static void main(String[] args) {
		Bicicleta b1 = new Bicicleta("B-01");
		Bicicleta b2 = new Bicicleta("B-02", 120.5);

		b1.entregar();                   // cambia b1; b2 no se entera
		System.out.println("B-01 disponible: " + b1.isDisponible());
		System.out.println("B-02 disponible: " + b2.isDisponible());
		b1.recibir(7.5);
		System.out.println("B-01 recorrió " + b1.getKilometros() + " km");
		System.out.println("Registradas: " + Bicicleta.getRegistradas());

		// recibir sin una entrega previa lanza IllegalStateException
		try {
			b2.recibir(3.0);             // nadie la había retirado
		} catch (IllegalStateException e) {
			System.out.println("Rechazado: " + e.getMessage());
		}
	}
}
