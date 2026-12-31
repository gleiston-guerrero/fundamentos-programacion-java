import java.io.File;

public class TamanoCarpeta {
	static long tamano(File elemento) {
		if (elemento.isFile()) {  // caso base: un archivo no contiene otros
			return elemento.length();
		}
		long total = 0;
		File[] contenido = elemento.listFiles();
		if (contenido != null) {  // es null si la carpeta no puede leerse
			for (File hijo : contenido) {
				total += tamano(hijo);
			}
		}
		return total;
	}

	public static void main(String[] args) {
		System.out.println("Bytes: " + tamano(new File("documentos")));
	}
}
