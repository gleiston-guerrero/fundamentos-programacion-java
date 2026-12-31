import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GeneradorPalabrasAhorcado {
	public static void main(String[] args) throws IOException {
		List<String> lineas = new ArrayList<>();
		
		agregarCategoria(lineas, "ciudades", new String[]{
			"Madrid","Barcelona","Valencia","Sevilla","Bilbao",
			"Zaragoza","Granada","Cordoba","Malaga","Murcia",
			"Quito","Guayaquil","Cuenca","Loja","Ambato",
			"Ibarra","Tulcan","Riobamba","Manta","Machala",
			"Bogota","Medellin","Cali","Cartagena","Barranquilla",
			"Bucaramanga","Pasto","Popayan","Neiva","Manizales",
			"Lima","Cusco","Arequipa","Trujillo","Piura",
			"Tacna","Iquitos","Puno","Chiclayo","Huancayo",
			"Santiago","Valparaiso","Concepcion","Temuco","Antofagasta",
			"Iquique","LaSerena","Talca","Osorno","Arica",
			"BuenosAires","Rosario","Mendoza","Salta","Tucuman",
			"LaPlata","Montevideo","Asuncion","LaPaz","SantaCruz"
		});
		
		agregarCategoria(lineas, "plantas", new String[]{
			"Rosa","Tulipan","Orquidea","Girasol","Lavanda",
			"Jazmin","Camelia","Margarita","Begonia","Azalea",
			"Pino","Cedro","Eucalipto","Roble","Arce",
			"Abeto","Sauce","Olivo","Palmera","Cipres",
			"Albahaca","Menta","Romero","Tomillo","Salvia",
			"Perejil","Cilantro","Laurel","Eneldo","Hierbabuena",
			"Cactus","Suculenta","Aloe","Nopal","Agave",
			"Biznaga","Maguey","Yuca","Bromelia","Helecho"
		});
		
		agregarCategoria(lineas, "personajes", new String[]{
			"DonQuijote","SanchoPanza","Hamlet","Macbeth","Ulises",
			"Penelope","Aquiles","Hector","Edipo","Antigona",
			"SherlockHolmes","Watson","Lazarillo","Celestina","Dulcinea",
			"RobinHood","Merlin","Arturo","Lancelot","Galahad",
			"Zeus","Hera","Atenea","Apolo","Artemisa",
			"Hermes","Poseidon","Hades","Perseo","Medusa",
			"Hercules","Teseo","Jason","Orfeo","Pandora",
			"Prometeo","Icaro","Dedalo","Minotauro","Narciso"
		});
		
		agregarCategoria(lineas, "animales", new String[]{
			"Perro","Gato","Caballo","Vaca","Toro",
			"Oveja","Cabra","Cerdo","Conejo","Gallina",
			"Aguila","Condor","Paloma","Canario","Loro",
			"Buho","Halcon","Pato","Ganso","Flamenco",
			"Leon","Tigre","Jaguar","Puma","Leopardo",
			"Lobo","Zorro","Oso","Panda","Koala",
			"Elefante","Jirafa","Cebra","Hipopotamo","Rinoceronte",
			"Mono","Gorila","Chimpance","Orangutan","Perezoso"
		});
		
		agregarCategoria(lineas, "profesiones", new String[]{
			"Medico","Ingeniero","Arquitecto","Abogado","Docente",
			"Programador","Analista","Contador","Enfermero","Farmaceutico",
			"Piloto","Mecanico","Electricista","Soldador","Carpintero",
			"Albañil","Agronomo","Biologo","Quimico","Fisico",
			"Matematico","Estadistico","Administrador","Economista","Auditor",
			"Psicologo","Sociologo","Periodista","Escritor","Editor"
		});
		
		agregarCategoria(lineas, "tecnologia", new String[]{
			"Computadora","Teclado","Mouse","Monitor","Servidor",
			"Router","Switch","Firewall","Impresora","Escaner",
			"Algoritmo","Programa","Variable","Funcion","Metodo",
			"Clase","Objeto","Interfaz","Paquete","Modulo",
			"Compilador","Interprete","Depurador","Repositorio","Commit",
			"Rama","Version","Integracion","Prueba","Despliegue",
			"BaseDeDatos","Tabla","Registro","Consulta","Indice",
			"ClavePrimaria","Transaccion","Respaldo","Esquema","Vista"
		});
		
		// Cuenta las palabras: ni los rótulos de categoría ni las líneas en blanco lo son.
		long total = lineas.stream()
			.filter(linea -> !linea.isEmpty() && !linea.startsWith("[")).count();
		
		// Escribe una palabra por línea; si el archivo ya existe, lo reemplaza.
		Files.write(Path.of("ahorcado_palabras.txt"), lineas);
		System.out.println("Archivo ahorcado_palabras.txt generado con " + total + " palabras.");
	}
	
	public static void agregarCategoria(List<String> lineas, String categoria, String[] palabras) {
		lineas.add("[" + categoria + "]");
		for (String palabra : palabras) { // String... admite cualquier cantidad de palabras
			lineas.add(palabra);
		}
		lineas.add("");
	}
}
