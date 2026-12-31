public class TramaSensor {
	record Lectura(boolean alarma, int estado, int decimas) {}

	static Lectura decodificar(int trama) {
		if (trama < 0 || trama > 0xFFFF) {
			throw new IllegalArgumentException("Se esperan 16 bits.");
		}
		boolean alarma = (trama & 0x8000) != 0;  // bit 15
		int estado = (trama >>> 12) & 0b111;     // bits 14 a 12
		int decimas = trama & 0x0FFF;            // bits 11 a 0
		if ((decimas & 0x0800) != 0) {           // bit de signo del campo
			decimas -= 0x1000;                   // resta 2 elevado a 12
		}
		return new Lectura(alarma, estado, decimas);
	}

	static int codificar(Lectura l) {
		int bitAlarma = l.alarma() ? 0x8000 : 0;
		// << 12 devuelve el estado a los bits 14 a 12
		return bitAlarma | (l.estado() << 12) | (l.decimas() & 0x0FFF);
	}

	static String nombreEstado(int estado) {
		return switch (estado) {
			case 0 -> "apagada";
			case 1 -> "en espera";
			case 2 -> "en marcha";
			case 3 -> "averiada";
			default -> "desconocido (" + estado + ")";
		};
	}

	public static void main(String[] args) {
		String[] tramas = {"20D6", "AF83", "7000"};
		for (String texto : tramas) {
			int trama = Integer.parseInt(texto, 16);  // base 16
			String bits = Integer.toBinaryString(0x10000 | trama)
					.substring(1);
			Lectura l = decodificar(trama);
			System.out.println(texto + " = " + bits + " -> "
					+ l.decimas() / 10.0 + " °C, " + nombreEstado(l.estado())
					+ (l.alarma() ? ", ALARMA" : ""));
		}
		int fallos = 0;
		for (int trama = 0; trama <= 0xFFFF; trama++) {  // todas
			if (codificar(decodificar(trama)) != trama) {
				fallos++;
			}
		}
		System.out.println("Tramas que no se recuperan: " + fallos);
	}
}
