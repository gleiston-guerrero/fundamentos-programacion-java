package ahorro;

public record PlanAhorro(double aporteMensual, double tasaAnual, int anios) {
	public PlanAhorro {
		if (aporteMensual < 0 || tasaAnual < 0 || anios < 1) {
			throw new IllegalArgumentException("Plan fuera de rango.");
		}
	}

	public double aportado(int anio) {
		return aporteMensual * 12 * anio;
	}

	// Saldo al terminar cada año; la posición 0 es el comienzo del plan
	public double[] saldos() {
		double[] saldos = new double[anios + 1];
		double tasaMensual = tasaAnual / 100 / 12;
		double saldo = 0;
		for (int mes = 1; mes <= anios * 12; mes++) {
			saldo = saldo * (1 + tasaMensual) + aporteMensual;
			if (mes % 12 == 0) {
				saldos[mes / 12] = saldo;
			}
		}
		return saldos;
	}
}
