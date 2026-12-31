import java.math.BigDecimal;
class CuentaAcademica {
	private String estudiante;
	private BigDecimal saldo;
	public CuentaAcademica(String estudiante, BigDecimal saldoInicial) {
		this.estudiante = estudiante;
		this.saldo = saldoInicial;
	}
	public String getEstudiante() { return estudiante; }
	public BigDecimal getSaldo() { return saldo; }
	public boolean registrarPago(BigDecimal valor) {
		if (valor.signum() <= 0 || valor.compareTo(saldo) > 0) {
			return false; // el estado no cambia
		}
		saldo = saldo.subtract(valor);
		return true;
	}
}
// Archivo: GestionCuentaAcademica.java (nombre de su única clase public)
public class GestionCuentaAcademica {
	public static void main(String[] args) {
		CuentaAcademica cuenta = new CuentaAcademica("Elena", new BigDecimal("250.00"));
		if (cuenta.registrarPago(new BigDecimal("50.00"))) {
			System.out.println("Nuevo saldo: " + cuenta.getSaldo());
		} else {
			System.out.println("No fue posible registrar el pago.");
		}
	}
}
