# Código de los programas del libro

Esta carpeta reúne los programas completos en Java de *Fundamentos de programación con Java*, extraídos directamente de los listados del libro. Cada capítulo tiene su carpeta (`capNN`) y cada programa, una subcarpeta con el nombre de la etiqueta de su listado; si un listado declara varias clases públicas, cada una está en su propio archivo. Se publica en el repositorio https://github.com/gleiston-guerrero/fundamentos-programacion-java.

## Material en línea

La carpeta `material-en-linea/` reúne lo que complementa al libro y no se imprime en él:

- [MaterialEnLinea.pdf](material-en-linea/MaterialEnLinea.pdf): conversión entre formatos de intercambio, cliente en C++ del servicio web, mensajería con MQTT, captura automatizada de exámenes, los ocho pasos de los ejercicios del Capítulo 5, un análisis de rendimientos financieros, el problema de las calificaciones en Go, C#, Scala y Prolog, y las interfaces de programación de la inteligencia artificial generativa.
- [servicios-ia.md](material-en-linea/servicios-ia.md): servicios de inteligencia artificial y versiones de las herramientas, con su fecha de actualización.

En la tabla de contenido, los programas de `cap20` relacionados con JSON, MQTT y exámenes corresponden a ese material.

## Licencia

El código de este repositorio se distribuye con la licencia MIT: puede usarse, copiarse, modificarse y redistribuirse, también en programas comerciales, si se conserva el aviso de autoría. El texto con valor legal está en [LICENSE](LICENSE), en inglés; [LICENCIA.es.md](LICENCIA.es.md) contiene una traducción informativa al español. La licencia no alcanza al texto, las figuras ni las tablas del libro.

## Compilación

El libro usa Java SE 25. Todos los programas se compilaron con el JDK 25, y las pruebas de los proyectos Maven pasan con él. También funcionan con Java SE 21, la versión de soporte prolongado anterior, salvo estos tres:

| Carpeta | Forma que Java 21 no admite | Equivalente en Java 21 |
|---|---|---|
| `cap07/programaCompacto` | `void main()` sin clase, `IO.println` e `IO.readln` (Java 25) | Clase con `public static void main(String[] args)`, `System.out.println` y `Scanner` |
| `cap17/variablesSinNombre` | Variable sin nombre, `_` (Java 22), en un programa compacto (Java 25) | Un nombre cualquiera, como `ignorada`, dentro de una clase con sus `import` |
| `cap18/antesDeSuper` | Instrucciones antes de `super(...)` (Java 25) | Método estático que comprueba los datos y devuelve el argumento de `super` |

Los archivos `pom.xml` están preparados para Java 25. Para usarlos con el JDK 21 se escribe 21 en lugar de 25 en `maven.compiler.release` (o en `java.version`, en los proyectos con Spring Boot) y, en los proyectos con JavaFX, `21.0.13` en lugar de `25.0.5.1`, porque JavaFX 25 exige un JDK 23 o posterior. Con esos cambios, las 37 pruebas pasan también con el JDK 21.

Las pruebas se ejecutan con `mvn test` y las ventanas JavaFX se abren con `mvn javafx:run`. Al abrir una ventana, las versiones recientes de Java pueden mostrar en la consola una advertencia sobre el acceso a métodos nativos (`--enable-native-access`), que no impide usar el programa. Las carpetas `target/` no se versionan. `FormularioMinutos` (archivos `.java` y `.form`) necesita el complemento Swing UI Designer y solo funciona ejecutado desde IntelliJ IDEA; `VentanaMinutos` funciona también con Maven. Para compilar y ejecutar un programa, desde su subcarpeta:

```
javac -encoding UTF-8 *.java
java NombreDeLaClasePrincipal
```

Para ejecutar un programa compacto basta la orden `java` seguida del nombre del archivo, por ejemplo `java IngresoCompacto.java`, sin compilarlo antes.

Diez carpetas contienen clases que dependen de otras y no compilan solas. En PowerShell, desde esta carpeta:

```
# cap14/listado022 usa Cliente de listado021; cap14/listado028 usa Cliente de listado027
javac -encoding UTF-8 -d salida/listado022 cap14/listado021/Cliente.java cap14/listado022/SistemaClientes.java
java -cp salida/listado022 SistemaClientes
javac -encoding UTF-8 -d salida/listado028 cap14/listado027/Cliente.java cap14/listado028/SistemaClientes.java
java -cp salida/listado028 SistemaClientes

# Capítulo 23: las nueve carpetas forman un solo programa y se compilan juntas
javac -encoding UTF-8 -d salida/cap23 (Get-ChildItem cap23 -Recurse -Filter *.java).FullName
java -cp salida/cap23 PruebasServicioVentas
```

- `cap19/errorCompilacionTipos` **no compila a propósito**: ilustra un error de compilación por incompatibilidad de tipos.
- `cap23/proyectoDAOPostgres` y `cap23/proyectoSistema` necesitan el controlador JDBC de PostgreSQL en la ruta de clases (`java -cp ".;postgresql-42.7.15.jar" SistemaVentas` en Windows), la base de datos creada con el guion del Listado 23.2 (`cap23/inventario.sql`) y las variables de entorno `DB_USUARIO` y `DB_CLAVE`. Las pruebas `PruebasServicioVentas` se ejecutan sin base de datos, con `ProductoDAOMemoria`.
- `cap24/prestamoEquipos` necesita el mismo controlador para ejecutarse, una base de datos llamada `prestamos` creada con `prestamos.sql` y las variables de entorno `PRESTAMOS_USUARIO` y `PRESTAMOS_CLAVE`. `cap24/conciliacionPagos` se ejecuta en su propia carpeta, donde están `facturas.csv` y `banco.csv`.
- `cap17/lecturaArchivo` y `cap17/donacionesAlimentos` leen un archivo de texto (`notas.txt` y `donaciones.txt`) que está en su propia carpeta y deben ejecutarse desde ella. `cap15/tamanoCarpeta` mide una carpeta llamada `documentos`, que el lector crea o cambia por otra.
- `cap17/propagacionExcepcion` termina con una excepción a propósito, para mostrar la traza de pila.
- `cap19/pruebasJUnit` es un proyecto Maven con diez pruebas; se ejecutan con `mvn test` desde su carpeta.
- Los programas marcados como *Maven* requieren bibliotecas externas (Spring Boot, Gson, Eclipse Paho, Tess4J, FlatLaf, JavaFX, H2, JUnit) declaradas en un archivo `pom.xml`, como explica el Capítulo 20 del libro; no se compilan con `javac` solo. Cada proyecto del capítulo 25 tiene su propio `pom.xml`. Los del capítulo 20 se reparten en cuatro proyectos, que se compilan desde `cap20` con `mvn -f pom-json.xml compile`, `mvn -f pom-servicio-web.xml compile`, `mvn -f pom-mqtt.xml compile` y `mvn -f pom-examenes.xml compile`. Estos archivos sirven para compilar los listados tal como aparecen en el libro; para poner en marcha los servicios hacen falta la base de datos, el broker MQTT o Tesseract, según el caso, y seguir los pasos del capítulo. El servicio web de calificaciones usa el paquete `calificaciones`: en un proyecto propio, sus clases van en `src/main/java/calificaciones`.

## Contenido

| Capítulo | Carpeta | Listado | Estado |
|---|---|---|---|
| 1 | `cap01/programaInteresSimpleJava` | Programa para calcular el interés (Java) | compila |
| 1 | `cap01/programaNotasJava` | Programa para procesar calificaciones (Java) | compila |
| 6 | `cap06/javaOOCalificaciones` | Resolución orientada a objetos del problema de calificaciones en Java | compila |
| 7 | `cap07/programaMinimoJava` | Programa mínimo: minutos de tardanza sobre la tolerancia (Java) | compila |
| 7 | `cap07/programaCompacto` | Programa mínimo en forma compacta, para Java 25 (Java) | compila; necesita Java 25 |
| 8 | `cap08/ShadowingEjemplo` | Sombreado de un atributo de clase por una variable local (Java) | compila |
| 8 | `cap08/cap07ConsultaIA` | Consulta a un modelo de lenguaje local mediante su API (Java) | compila |
| 9 | `cap09/promedioNValores` | Cálculo del promedio de N valores (Java) | compila |
| 9 | `cap09/ecuacionCuadratica` | Resolución de una ecuación cuadrática (Java) | compila |
| 9 | `cap09/ecuacionCuadraticaRI` | Resolución de una ecuación cuadrática con tratamiento de raíces complejas (Java) | compila |
| 9 | `cap09/palindromo` | Determinación de si una palabra es palíndroma (Java) | compila |
| 9 | `cap09/edadExacta` | Cálculo de la edad exacta a partir de la fecha de nacimiento (Java) | compila |
| 9 | `cap09/edadExactaVP` | Cálculo de la edad exacta con las clases LocalDate y Period (Java) | compila |
| 9 | `cap09/mcdEuclides` | Cálculo del máximo común divisor mediante el algoritmo de Euclides (Java) | compila |
| 9 | `cap09/mcm` | Cálculo del mínimo común múltiplo (Java) | compila |
| 11 | `cap11/cap10-multaBiblioteca` | Multa por retraso con selección simple, doble, encadenada y anidada (Java) | compila |
| 11 | `cap11/cap10-tarifaEnvio` | Tarifa de envío por zona con una expresión switch (Java) | compila |
| 11 | `cap11/entradaMuseo` | Precio de la entrada a un museo (Java) | compila |
| 11 | `cap11/prestamoEquipo` | Respuesta a una solicitud de préstamo (Java) | compila |
| 11 | `cap11/calculadora` | Calculadora de cuatro operaciones (Java) | compila |
| 11 | `cap11/horarioAtencion` | Consulta del horario de atención (Java) | compila |
| 12 | `cap12/torneoTodosContraTodos` | Calendario de un torneo de todos contra todos (Java) | compila |
| 12 | `cap12/lecturasSensor` | Lecturas de un sensor con break y continue (Java) | compila |
| 12 | `cap12/lecturaValidada` | Lectura validada con un máximo de tres intentos (Java) | compila |
| 12 | `cap12/camaraFria` | Control de las temperaturas de una cámara fría (Java) | compila |
| 12 | `cap12/diasExistencias` | Días que cubren las existencias con consumo creciente (Java) | compila |
| 12 | `cap12/ocupacionSalas` | Ocupación semanal de tres salas (Java) | compila |
| 12 | `cap12/digitoVerificador` | Comprobación de un dígito verificador con la fórmula de Luhn (Java) | compila |
| 13 | `cap13/RegistroIngresoJavaMin` | Programa Java completo para registrar el ingreso del personal (entrada por teclado) | compila |
| 13 | `cap13/listado013` | Ejercicio integrador en una sola función main (Java) | compila |
| 13 | `cap13/IntegradorFinanzasEstadistica` | Ejercicio integrador de análisis financiero-estadístico en una sola función main (Java) | compila |
| 13 | `cap13/IntegradorFacturacionAgua` | Facturación de consumo de agua por bloques (Java) | compila |
| 13 | `cap13/IntegradorCajero` | Simulación de un cajero automático (Java) | compila |
| 14 | `cap14/ejemploCompletoArreglo` | Ejemplo completo con arreglos unidimensionales (Java) | compila |
| 14 | `cap14/listado018` | Declaración y acceso básico a una matriz (Java) | compila |
| 14 | `cap14/listado019` | Representación conceptual de filas y columnas (Java) | compila |
| 14 | `cap14/listado020` | Recorrido de una matriz con ciclos anidados (Java) | compila |
| 14 | `cap14/listado021` | Definición de una estructura simple para representar un cliente (Java) | compila |
| 14 | `cap14/listado022` | Acceso y manipulación de campos en una estructura compuesta (Java) | compila con listado021 |
| 14 | `cap14/listado023` | Validación de datos en una estructura compuesta (Java) | compila |
| 14 | `cap14/listado024` | Análisis de ventas mensuales en Java | compila |
| 14 | `cap14/listado025` | Matriz de ingresos por sucursal en Java | compila |
| 14 | `cap14/listado026` | Registro de clientes en Java usando record | compila |
| 14 | `cap14/listado027` | Archivo Cliente.java con la definición del record | compila |
| 14 | `cap14/listado028` | Archivo SistemaClientes.java que utiliza el record Cliente | compila con listado027 |
| 14 | `cap14/listado029` | Cálculo del promedio, la varianza y la desviación estándar en Java | compila |
| 15 | `cap15/responsabilidadUnicaMetodos` | Separación de responsabilidades en métodos simples (Java) | compila |
| 15 | `cap15/definicionInvocacionMetodos` | Definición e invocación de métodos en Java | compila |
| 15 | `cap15/composicionRetornos` | Composición de métodos mediante retorno de valores (Java) | compila |
| 15 | `cap15/factorialRecursivo` | Cálculo recursivo del factorial (Java) | compila |
| 15 | `cap15/tamanoCarpeta` | Tamaño de una carpeta y sus subcarpetas (Java) | compila |
| 15 | `cap15/fibonacciLlamadas` | Sucesión de Fibonacci con recursión y con un ciclo (Java) | compila |
| 16 | `cap16/precondicionesPromedio` | Validación de precondiciones en un método de cálculo (Java) | compila |
| 16 | `cap16/retornoCompuesto` | Retorno compuesto mediante un objeto de resultado (Java) | compila |
| 16 | `cap16/documentacionMetodoJava` | Documentación técnica básica de un método en Java | compila |
| 17 | `cap17/propagacionExcepcion` | Excepción que nadie captura (Java) | compila |
| 17 | `cap17/lecturaValidada` | Lectura de una nota que repite la pregunta (Java) | compila |
| 17 | `cap17/ordenFinally` | Orden de los bloques try, catch y finally (Java) | compila |
| 17 | `cap17/lecturaArchivo` | Lectura de un archivo con try con recursos (Java) | compila |
| 17 | `cap17/listaNotas` | Operaciones básicas con una lista (Java) | compila |
| 17 | `cap17/eliminacionSegura` | Eliminación de elementos de una lista (Java) | compila |
| 17 | `cap17/asistenciaTalleres` | Operaciones de conjuntos (Java) | compila |
| 17 | `cap17/conteoPedidos` | Suma por categoría con un mapa (Java) | compila |
| 17 | `cap17/ordenamientoVector` | Ordenamiento de un vector y Arrays.sort (Java) | compila |
| 17 | `cap17/ordenCalificaciones` | Ordenamiento por uno y dos criterios (Java) | compila |
| 17 | `cap17/variablesSinNombre` | Agrupación de lecturas con variables sin nombre, para Java 25 (Java) | compila; necesita Java 25 |
| 17 | `cap17/donacionesAlimentos` | Registro de donaciones: tres archivos (Java) | compila |
| 18 | `cap18/claseInvariantes` | Clase Bicicleta con estado protegido (Java) | compila |
| 18 | `cap18/igualdadObjetos` | Igualdad de socios según su documento (Java) | compila |
| 18 | `cap18/relacionesObjetos` | Estación compuesta de anclajes que alojan bicicletas (Java) | compila |
| 18 | `cap18/herenciaBicicletas` | Bicicleta eléctrica como subclase de Bicicleta (Java) | compila |
| 18 | `cap18/antesDeSuper` | Bicicleta de carga que comprueba sus datos antes de llamar a super, para Java 25 (Java) | compila; necesita Java 25 |
| 18 | `cap18/composicionHerencia` | Registro que contiene un conjunto y delega en él (Java) | compila |
| 18 | `cap18/interfazTarifas` | Interfaz de tarifas y dos implementaciones (Java) | compila |
| 18 | `cap18/claseAbstracta` | Clase abstracta con la estructura común de los informes (Java) | compila |
| 18 | `cap18/tiposSellados` | Medios de pago como jerarquía sellada de registros (Java) | compila |
| 18 | `cap18/sistemaAlquiler` | Pruebas del servicio de alquiler (Java) | compila |
| 19 | `cap19/cajaNegraClasificacion` | Prueba básica de caja negra para un método de clasificación (Java) | compila |
| 19 | `cap19/seguimientoFlujoInterno` | Seguimiento del flujo interno mediante trazas temporales (Java) | compila |
| 19 | `cap19/errorCompilacionTipos` | Ejemplo de error de compilación por incompatibilidad de tipos (Java) | no compila (intencional) |
| 19 | `cap19/errorEjecucionRango` | Ejemplo de error de ejecución por acceso fuera de rango (Java) | compila |
| 19 | `cap19/errorLogicoPromedio` | Ejemplo de error lógico en el cálculo de un promedio (Java) | compila |
| 19 | `cap19/refactorizacionSinAlterar` | Refactorización sin alterar el comportamiento observable (Java) | compila |
| 19 | `cap19/eliminacionDuplicacion` | Eliminación de duplicación mediante extracción de método (Java) | compila |
| 19 | `cap19/pruebasJUnit` | Pruebas automatizadas con JUnit, dos clases de prueba (Java) | Maven |
| 20 | `cap20/secuenciaIntegracionJava` | Secuencia básica de integración en una aplicación académica (Java) | compila |
| 20 | `cap20/coordinacionModulosJava` | Coordinación entre módulos mediante una entidad compartida (Java) | compila |
| 20 | `cap20/validacionComportamientoConjunto` | Validación del comportamiento conjunto en una aplicación integrada (Java) | compila |
| 20 | `cap20/separacionLogicaDatos` | Separación entre datos de una entidad y lógica de procesamiento (Java) | compila |
| 20 | `cap20/pasoColeccionesJava` | Paso de colecciones entre módulos de una aplicación (Java) | compila |
| 20 | `cap20/persistenciaBasicaJava` | Persistencia básica de registros en un archivo de texto (Java) | compila |
| 20 | `cap20/mutabilidadControladaJava` | Mutabilidad controlada en una entidad compartida (Java) | compila |
| 20 | `cap20/integridadCompartidaJava` | Validación de integridad sobre datos compartidos (Java) | compila |
| 20 | `cap20/registroConsultaJava` | Registro y consulta de datos en una miniaplicación Java | compila |
| 20 | `cap20/procesamientoModularJava` | Procesamiento modular de información en una colección (Java) | compila |
| 20 | `cap20/consolidacionResultadosJava` | Consolidación de resultados en una miniaplicación integrada (Java) | compila |
| 20 | `cap20/javaProcesaJsonCalificaciones` | Programa en Java que lee el archivo JSON, procesa los datos y presenta resultados | Maven |
| 20 | `cap20/javaPostgreSQLCalificaciones` | Programa en Java que consulta PostgreSQL y procesa las calificaciones recuperadas | compila |
| 20 | `cap20/javaModeloCalificacionWs` | Modelo Java para representar los registros de la tabla calificaciones | compila |
| 20 | `cap20/javaRepositorioCalificacionWs` | Repositorio Java con JdbcTemplate para la tabla calificaciones | Maven |
| 20 | `cap20/javaServicioCalificacionWs` | Servicio Java para recuperar calificaciones y construir un resumen | Maven |
| 20 | `cap20/javaControladorCalificacionWs` | Controlador REST en Java para exponer las calificaciones mediante HTTP | Maven |
| 20 | `cap20/javaAplicacionPrincipalWs` | Clase principal para iniciar el servicio web en Java | Maven |
| 20 | `cap20/javaModeloEventoMqtt` | Modelo Java del evento de calificación publicado mediante MQTT | compila |
| 20 | `cap20/javaRepositorioEventoMqtt` | Repositorio Java que recupera calificaciones desde PostgreSQL para publicarlas como eventos | Maven |
| 20 | `cap20/javaPublicadorMqtt` | Publicador Java que envía eventos de calificaciones al broker MQTT | Maven |
| 20 | `cap20/mainExamenApi` | Clase principal para iniciar la API de procesamiento de exámenes (Java) | Maven |
| 20 | `cap20/javaStudentData` | Clase StudentData para almacenar los datos reconocidos del examen (Java) | Maven |
| 20 | `cap20/javaExamResponse` | Clase ExamResponse para representar la respuesta final de la API (Java) | Maven |
| 20 | `cap20/javaAnswerKeyService` | Servicio Java para almacenar claves de corrección y asignaturas | Maven |
| 20 | `cap20/javaOcrService` | Servicio Java para ejecutar OCR sobre la imagen del examen | Maven |
| 20 | `cap20/javaTextParsingUtil` | Utilidad Java para extraer campos del texto reconocido del examen | Maven |
| 20 | `cap20/javaExamProcessingService` | Servicio principal Java para procesar la imagen, extraer datos y calcular la nota | Maven |
| 20 | `cap20/javaExamController` | Controlador REST Java para recibir la imagen y devolver el resultado del examen | Maven |
| 20 | `cap20/cap18ServicioIA` | Servicio de IA como componente intercambiable (Java) | compila |
| 21 | `cap21/adivinarNumero` | Juego de consola: adivinar el número (Java) | compila |
| 21 | `cap21/piedraPapelTijera` | Juego de consola: piedra, papel o tijera (Java) | compila |
| 21 | `cap21/parOImpar` | Juego de consola: par o impar (Java) | compila |
| 21 | `cap21/caraOCruz` | Juego de consola: cara o cruz (Java) | compila |
| 21 | `cap21/dados` | Juego de consola: dados (Java) | compila |
| 21 | `cap21/generadorPalabrasAhorcado` | Generador del archivo de palabras para el ahorcado (Java) | compila |
| 21 | `cap21/ahorcado` | Juego de consola: el ahorcado (Java) | compila |
| 21 | `cap21/tresEnRaya` | Juego de consola: tres en raya con puntuaciones persistentes (Java) | compila |
| 21 | `cap21/damas` | Juego de consola: damas con puntuaciones persistentes (Java) | compila |
| 23 | `cap23/proyectoProducto` | Clase Producto del sistema de inventario y ventas (Java) | compila |
| 23 | `cap23/proyectoDAO` | Interfaz ProductoDAO de acceso a datos (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoDAOPostgres` | Implementación de ProductoDAO para PostgreSQL con JDBC (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoServicio` | Clase ServicioVentas con las reglas del negocio (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoVista` | Clase VistaConsola, responsable de la entrada y la salida (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoControlador` | Clase ControladorVentas, que coordina la vista con el modelo (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoSistema` | Clase SistemaVentas, que ensambla el sistema (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoDAOMemoria` | Implementación en memoria de ProductoDAO para las pruebas (Java) | compila con el resto de cap23 |
| 23 | `cap23/proyectoPruebas` | Pruebas automatizadas de las reglas del negocio (Java) | compila con el resto de cap23 |
| 24 | `cap24/repartoCuenta` | Ejercicio 1: reparto exacto de una cuenta entre varias personas (Java) | compila |
| 24 | `cap24/tarifaEstacionamiento` | Ejercicio 2: tarifa de estacionamiento con gracia, fracciones y tope diario (Java) | compila |
| 24 | `cap24/validadorIsbn` | Ejercicio 3: validación del dígito de control de un ISBN (Java) | compila |
| 24 | `cap24/tablaAmortizacion` | Ejercicio 4: tabla de pagos de un préstamo con cuota fija (Java) | compila |
| 24 | `cap24/tramaSensor` | Ejercicio 5: decodificación de una trama de 16 bits (Java) | compila |
| 24 | `cap24/compresionSeries` | Ejercicio 6: compresión y recuperación de un texto por longitud de series (Java) | compila |
| 24 | `cap24/frecuenciaPalabras` | Ejercicio 7: recuento de las palabras más frecuentes de un texto (Java) | compila |
| 24 | `cap24/verificadorDelimitadores` | Ejercicio 8: comprobación de delimitadores mediante una pila (Java) | compila |
| 24 | `cap24/asientosContiguos` | Ejercicio 9: búsqueda de asientos contiguos cercanos al centro (Java) | compila |
| 24 | `cap24/informeParadigmas` | Ejercicio 10: informe de ventas en tres paradigmas (Java) | compila |
| 24 | `cap24/certificadoAsistencia` | Ejercicio 11: método recibido con defectos y versión corregida (Java) | compila |
| 24 | `cap24/simulacionCajas` | Ejercicio 12: simulación de la espera según el número de cajas (Java) | compila |
| 24 | `cap24/evaluadorExpresiones` | Ejercicio 13: evaluador de expresiones aritméticas con dos pilas y sus pruebas (Java) | compila |
| 24 | `cap24/conciliacionPagos` | Ejercicio 14: conciliación de facturas y pagos leídos de archivos (Java) | compila |
| 24 | `cap24/planificadorTareas` | Ejercicio 15: planificación de tareas con orden topológico y camino crítico (Java) | compila |
| 24 | `cap24/servicioPedidos` | Ejercicio 16: servicio web de consulta de pedidos y su cliente (Java) | compila |
| 24 | `cap24/prestamoEquipos` | Ejercicio 17: préstamo de equipos con transacciones en PostgreSQL y sus pruebas (Java) | compila |
| 24 | `cap24/reservasSalas` | Ejercicio 18: sistema de reservas de salas y sus pruebas (Java) | compila |
| 25 | `cap25/objetosSwing` | Sección 25.2: de horas a minutos con Swing y FlatLaf, por código y con el diseñador (Java) | Maven |
| 25 | `cap25/objetosJavafx` | Sección 25.2: de horas a minutos con JavaFX y FXML (Java) | Maven |
| 25 | `cap25/presupuestoPintura` | Ejercicio 1: presupuesto de pintura con Swing y FlatLaf (Java) | Maven |
| 25 | `cap25/planAhorro` | Ejercicio 2: plan de ahorro interactivo con JavaFX (Java) | Maven |
| 25 | `cap25/inscripcionTaller` | Ejercicio 3: formulario de inscripción con JavaFX y FXML (Java) | Maven |
| 25 | `cap25/registroGastos` | Ejercicio 4: registro de gastos con Swing y FlatLaf (Java) | Maven |
| 25 | `cap25/archivosDuplicados` | Ejercicio 5: buscador de archivos duplicados con Swing y FlatLaf (Java) | Maven |
| 25 | `cap25/tableroTareas` | Ejercicio 6: tablero de tareas con JavaFX (Java) | Maven |
| 25 | `cap25/reservasVentana` | Ejercicio 7: ventana para el sistema de reservas de salas con JavaFX (Java) | Maven |
| 25 | `cap25/tallerReparaciones` | Ejercicio 8: taller de reparaciones con Swing, FlatLaf y H2 (Java) | Maven |

Resumen: 134 programas compilan con `javac`, 26 requieren Maven y 1 no compila de forma intencional.
