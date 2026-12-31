public class PruebaEstacion {
	public static void main(String[] args) {
		Estacion parque = new Estacion("Parque", 3);
		Estacion terminal = new Estacion("Terminal", 2);
		parque.anclar(new Bicicleta("B-01"));
		parque.anclar(new Bicicleta("B-02"));

		Bicicleta usada = parque.retirar();
		usada.recibir(4.2);
		terminal.anclar(usada);          // el mismo objeto, otra estación

		System.out.println("Libres en Parque: " + parque.libres());
		System.out.println("Libres en Terminal: " + terminal.libres());
		System.out.println(usada.getCodigo() + ": "
			+ usada.getKilometros() + " km");
	}
}
