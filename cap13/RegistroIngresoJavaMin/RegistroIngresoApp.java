/*
* Registro de ingreso del personal.
* Entrada: idEmpleado (entero), horaIngreso (HH:mm).
* Proceso: calcular minutos de tardanza respecto a horaInicioJornada.
* Salida: estado (PUNTUAL/TARDANZA) y mensajes para distintos destinatarios.
*/
// LocalTime representa una hora del día sin fecha: rechaza por sí sola un 25:00
import java.time.LocalTime;
// Excepción que lanza LocalTime.parse cuando el texto no tiene la forma HH:mm
import java.time.format.DateTimeParseException; 
// Scanner entrega siempre texto; convertirlo y validarlo es tarea del programa
import java.util.Scanner;                       

// El archivo debe llamarse RegistroIngresoApp.java, igual que la clase public
public class RegistroIngresoApp {               
	// Todo está en main, sin métodos propios, para leerlo de arriba abajo
	public static void main(String[] args) {    
		
		// -----------------------------
		// Declaración de constantes
		// -----------------------------
		
		// Si cambia el horario de la organización, solo se modifica esta línea
		final LocalTime horaInicioJornada = LocalTime.of(8, 0); 
		
		// Regla del negocio: con 5 minutos exactos el ingreso todavía se considera puntual
		final int toleranciaMinutos = 5;
		// -----------------------------
		// Canal de entrada
		// -----------------------------
		
		// Un solo Scanner para todo el programa: dos sobre System.in se quitarían datos
		Scanner sc = new Scanner(System.in); 
		
		// -----------------------------
		// Ingreso de datos
		// -----------------------------
		
		// print, y no println, deja el cursor en la misma línea que la pregunta
		System.out.print("Digite el ID del empleado: "); 
		// nextLine consume la línea completa; nextInt dejaría pendiente el salto de línea
		String idTexto = sc.nextLine();                  
		
		// El mensaje muestra el formato esperado y evita errores
		System.out.print("Digite la hora de ingreso (HH:mm): ");
		
		// Se guarda como texto: aún no se sabe si es una hora válida
		String horaTexto = sc.nextLine();                         
		
		// -----------------------------
		// Validación y conversión del ID
		// -----------------------------
		// null significa «sin valor válido»; 0 podría confundirse con un ID real
		Integer idEmpleado = null;  // Integer admite null; int no
		
		// La conversión puede fallar según lo que se haya tecleado
		try {
			// trim quita los espacios de los extremos, que harían fallar a parseInt
			idEmpleado = Integer.parseInt(idTexto.trim()); 
		} 
		// Llega aquí con «abc», con «12.5» o si se pulsa Intro sin escribir nada
		catch (NumberFormatException ex) {
			// No se avisa todavía: falta revisar el otro dato
			idEmpleado = null;
		}
		
		// -----------------------------
		// Validación y conversión de la hora
		// -----------------------------
		
		// Se declara fuera del try porque la verificación y el cálculo la necesitan después
		LocalTime horaIngreso = null; 
		// Un try por dato: así la falla de uno no impide revisar el otro
		try {
			// Exige dos dígitos en la hora: acepta 08:05 y rechaza 8:05
			horaIngreso = LocalTime.parse(horaTexto.trim()); 
		} 
		// Cada conversión lanza su propio tipo de excepción
		catch (DateTimeParseException ex) {
			// Mismo convenio que con el ID: null marca el dato que no se pudo convertir
			horaIngreso = null;
		}
		
		// -----------------------------
		// Verificación de datos inválidos
		// -----------------------------
		
		// Basta un dato inválido para no calcular: por eso se usa || y no &&
		if (idEmpleado == null || horaIngreso == null) { 
			// El mensaje dice qué revisar, no solo que hubo un error
			System.out.println("ERROR: datos inválidos. Verifique ID y formato de hora."); 
			
			// Salir aquí evita encerrar todo el cálculo siguiente en un else
			return;
		}
		// -----------------------------
		// Cálculo de minutos de tardanza
		// -----------------------------
		
		// En segundos desde la medianoche, dos horas se restan como enteros
		int segundosIngreso = horaIngreso.toSecondOfDay();
		
		// Las 08:00 equivalen a 8 * 3600 = 28800 segundos
		int segundosInicio = horaInicioJornada.toSecondOfDay();
		
		// Negativa si llegó antes de la hora, cero si llegó en punto, positiva si llegó después
		int diferencia = segundosIngreso - segundosInicio;
		// Sin valor inicial: cada rama debe asignarle uno
		int minutosTarde;
		
		// Sin esta decisión, quien llega a las 07:55 tendría -5 minutos de tardanza
		if (diferencia <= 0) {
			// Llegar antes no acumula minutos a favor
			minutosTarde = 0;
		} 
		else // Llegó después de la hora oficial
		{
			
			// 359 segundos son 5 minutos: aún dentro de la tolerancia
			minutosTarde = diferencia / 60;  // entera: descarta segundos
		}
		
		// -----------------------------
		// Determinación del estado
		// -----------------------------
		// Se calcula una vez y se reutiliza en las salidas
		String estado;
		
		// <= incluye el límite; con < cambiaría la regla del minuto 5
		if (minutosTarde <= toleranciaMinutos) {
			// Puntual no equivale a cero minutos de retraso
			estado = "PUNTUAL";                                  
		} 
		else // Desde el minuto 6
		{
			// Mayúsculas fijas: facilitan buscar y contar el estado después
			estado = "TARDANZA";
		}
		
		// -----------------------------
		// Salidas para distintos destinatarios
		// -----------------------------
		
		System.out.println("[Empleado] Estado de ingreso: " + estado); // Al empleado le basta el estado
		System.out.println("[Supervisor] Minutos tarde: " + minutosTarde); // El supervisor necesita la cantidad
		
		// -----------------------------
		// Registro de auditoría
		// -----------------------------
		
		System.out.println("[Auditoría] Registro generado para id=" 
		+ idEmpleado + ", hora=" + horaIngreso); // Aquí solo se muestra; un sistema real lo guardaría
		
		sc.close(); // Al final: cerrarlo antes impediría volver a leer del teclado
	} // Fin del método main
	
} // Fin de la clase
