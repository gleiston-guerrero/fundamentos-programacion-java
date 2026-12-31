import java.util.Scanner;

// Días completos que cubre un almacén cuyo consumo crece
public class DiasExistencias {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Existencias iniciales: ");
		int existencias = entrada.nextInt();
		System.out.print("Consumo del primer día: ");
		int consumo = entrada.nextInt();
		System.out.print("Aumento diario del consumo: ");
		int aumento = entrada.nextInt();
		System.out.print("Punto de pedido: ");
		int puntoPedido = entrada.nextInt();

		if (consumo <= 0 || aumento < 0) {
			System.out.println("El consumo debe ser positivo.");
		} else if (existencias <= puntoPedido) {
			System.out.println("Hacer el pedido antes de empezar.");
		} else {
			int dia = 0;
			int diaPedido = 0;    // 0 significa que todavía no se ha pedido
			// el día solo cuenta si alcanza para todo su consumo
			while (existencias >= consumo) {
				dia++;
				existencias -= consumo;
				consumo += aumento;
				if (diaPedido == 0 && existencias <= puntoPedido) {
					diaPedido = dia;
				}
			}
			System.out.println("Días cubiertos por completo: " + dia);
			System.out.println("Unidades sobrantes: " + existencias);
			if (diaPedido > 0) {
				System.out.println("Hacer el pedido el día " + diaPedido);
			} else {
				System.out.println("No se alcanzó el punto de pedido.");
			}
		}
		entrada.close();
	}
}
