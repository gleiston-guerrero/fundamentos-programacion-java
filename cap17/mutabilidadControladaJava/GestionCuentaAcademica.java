class CuentaAcademica {
	private String estudiante;
	private double saldo;
	
	public CuentaAcademica(String estudiante, double saldoInicial) {
		this.estudiante = estudiante;
		this.saldo = saldoInicial;
	}
	public String getEstudiante() { return estudiante; }
	
	public double getSaldo() { return saldo; }
	public boolean registrarPago(double valor) {
		if (valor <= 0 || valor > saldo) {
			return false; // el estado no cambia
		}
		saldo -= valor;
		return true;
	}
}

public class GestionCuentaAcademica {
	public static void main(String[] args) {
		CuentaAcademica cuenta = new CuentaAcademica("Elena", 250.0);
		if (cuenta.registrarPago(50.0)) {
			System.out.println("Nuevo saldo: " + cuenta.getSaldo());
		} else {
			System.out.println("No fue posible registrar el pago.");
		}
	}
}
