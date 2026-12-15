/*
* Registro de ingreso del personal.
* Entrada: idEmpleado (entero), horaIngreso (HH:mm).
* Proceso: calcular minutos de tardanza respecto a horaInicioJornada.
* Salida: estado (PUNTUAL/TARDANZA) y mensajes para distintos destinatarios.
*/
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

// Importa la clase LocalTime para manejar horas del día
import java.time.LocalTime;
// Importa la excepción que se produce si el formato de hora es incorrecto
import java.time.format.DateTimeParseException; 
// Importa la clase Scanner para leer datos desde el teclado
import java.util.Scanner;                       

// Declaración de la clase principal del programa
public class RegistroIngresoApp {               
	// Método principal donde inicia la ejecución del programa
	public static void main(String[] args) {    
		
		// -----------------------------
		// Declaración de constantes
		// -----------------------------
		
		// Define la hora oficial de inicio de la jornada laboral (08:00)
		final LocalTime horaInicioJornada = LocalTime.of(8, 0); 
		
		// Define la tolerancia máxima permitida en minutos antes de considerar tardanza
		final int toleranciaMinutos = 5;
		// -----------------------------
		// Creación del objeto Scanner
		// -----------------------------
		
		// Crea un objeto Scanner para capturar datos ingresados por el usuario desde el teclado
		Scanner sc = new Scanner(System.in); 
		
		// -----------------------------
		// Ingreso de datos
		// -----------------------------
		
		// Muestra un mensaje solicitando el identificador del empleado
		System.out.print("Digite el ID del empleado: "); 
		// Lee el texto ingresado por el usuario y lo almacena en la variable idTexto
		String idTexto = sc.nextLine();                  
		
		// Solicita al usuario la hora de ingreso en formato HH:mm
		System.out.print("Digite la hora de ingreso (HH:mm): ");
		
		// Lee el texto ingresado y lo guarda en la variable horaTexto
		String horaTexto = sc.nextLine();                         
		
		// -----------------------------
		// Validación y conversión del ID
		// -----------------------------
		// Declara una variable que almacenará el ID convertido a número entero
		Integer idEmpleado = null;  // Integer admite null; int no
		
		// Inicia un bloque de control de errores
		try {
			// Convierte el texto ingresado a número entero eliminando espacios en blanco
			idEmpleado = Integer.parseInt(idTexto.trim()); 
		} 
		// Captura el error si el texto no representa un número válido
		catch (NumberFormatException ex) {
			// Si ocurre error, asigna null para indicar que la conversión falló
			idEmpleado = null;
		}
		
		// -----------------------------
		// Validación y conversión de la hora
		// -----------------------------
		
		// Declara una variable para almacenar la hora convertida al tipo LocalTime
		LocalTime horaIngreso = null; 
		// Inicia bloque de control de errores para la conversión de la hora
		try {
			// Convierte el texto ingresado a un objeto LocalTime
			horaIngreso = LocalTime.parse(horaTexto.trim()); 
		} 
		// Captura la excepción si el formato de la hora es incorrecto
		catch (DateTimeParseException ex) {
			// Si ocurre error, se asigna null para indicar que la hora es inválida
			horaIngreso = null;
		}
		
		// -----------------------------
		// Verificación de datos inválidos
		// -----------------------------
		
		// Verifica si el ID o la hora no pudieron convertirse correctamente
		if (idEmpleado == null || horaIngreso == null) { 
			// Muestra mensaje de error al usuario
			System.out.println("ERROR: datos inválidos. Verifique ID y formato de hora."); 
			
			// Termina inmediatamente la ejecución del programa
			return;
		}
		// -----------------------------
		// Cálculo de minutos de tardanza
		// -----------------------------
		
		// Convierte la hora de ingreso a segundos desde medianoche
		int segundosIngreso = horaIngreso.toSecondOfDay();
		
		// Convierte la hora oficial de inicio a segundos desde medianoche
		int segundosInicio = horaInicioJornada.toSecondOfDay();
		
		// Calcula la diferencia en segundos entre la hora de ingreso y la hora oficial
		int diferencia = segundosIngreso - segundosInicio;
		// Declara una variable que almacenará los minutos de tardanza
		int minutosTarde;
		
		// Si la diferencia es cero o negativa significa que llegó puntual o antes
		if (diferencia <= 0) {
			// En ese caso no existe tardanza
			minutosTarde = 0;
		} 
		else // Si la diferencia es positiva
		{
			
			// Convierte la diferencia de segundos a minutos
			minutosTarde = diferencia / 60;  // entera: descarta segundos
		}
		
		// -----------------------------
		// Determinación del estado
		// -----------------------------
		// Declara una variable para almacenar el estado del ingreso
		String estado;
		
		// Si los minutos de tardanza están dentro del rango de tolerancia
		if (minutosTarde <= toleranciaMinutos) {
			// El empleado se considera puntual
			estado = "PUNTUAL";                                  
		} 
		else // Si supera la tolerancia establecida
		{
			// Se clasifica como tardanza                           
			estado = "TARDANZA";
		}
		
		// -----------------------------
		// Salidas para distintos destinatarios
		// -----------------------------
		
		System.out.println("[Empleado] Estado de ingreso: " + estado); // Informa al empleado si su ingreso fue puntual o tardío
		System.out.println("[Supervisor] Minutos tarde: " + minutosTarde); // Muestra al supervisor la cantidad exacta de minutos de tardanza
		
		// -----------------------------
		// Registro de auditoría
		// -----------------------------
		
		System.out.println("[Auditoría] Registro generado para id=" 
		+ idEmpleado + ", hora=" + horaIngreso); // Simula el registro del evento en un sistema de auditoría
		
		sc.close(); // Cierra el objeto Scanner liberando el recurso de entrada de datos
	} // Fin del método main
	
} // Fin de la clase
