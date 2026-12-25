import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class Alquiler {
	private final Socio socio;
	private final Bicicleta bicicleta;
	private final PoliticaTarifa tarifa;
	private final LocalDateTime inicio;
	private BigDecimal importe;          // null mientras siga abierto

	public Alquiler(Socio socio, Bicicleta bicicleta,
			PoliticaTarifa tarifa, LocalDateTime inicio) {
		this.socio = Objects.requireNonNull(socio);
		this.bicicleta = Objects.requireNonNull(bicicleta);
		this.tarifa = Objects.requireNonNull(tarifa);
		this.inicio = Objects.requireNonNull(inicio);
		bicicleta.entregar();            // si no puede, no hay alquiler
	}

	public BigDecimal cerrar(LocalDateTime fin, double kilometros) {
		if (!estaAbierto()) {
			throw new IllegalStateException("El alquiler ya se cerró.");
		}
		if (fin.isBefore(inicio)) {
			throw new IllegalArgumentException("El fin precede al inicio.");
		}
		bicicleta.recibir(kilometros);
		int minutos = (int) Duration.between(inicio, fin).toMinutes();
		importe = tarifa.calcular(minutos);
		return importe;
	}

	public boolean estaAbierto() { return importe == null; }
	public boolean esDe(Socio otro) { return socio.equals(otro); }
}
