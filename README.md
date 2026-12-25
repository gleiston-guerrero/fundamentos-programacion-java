# Código de los programas del libro

Esta carpeta reúne los programas completos en Java de *Fundamentos de programación con Java*, extraídos directamente de los listados del libro. Cada capítulo tiene su carpeta (`capNN`) y cada programa, una subcarpeta con el nombre de la etiqueta de su listado; si un listado declara varias clases públicas, cada una está en su propio archivo. Se publica en el repositorio https://github.com/gleiston-guerrero/fundamentos-programacion-java.

## Compilación

Los programas compilan con Java SE 21 (versión de soporte extendido usada en el libro) y con Java SE 25; ambas versiones se verificaron el 14 de diciembre de 2026; los programas de los capítulos 16 y 22, añadidos el 24 y el 23 de diciembre, se verificaron con Java 21. Para compilar y ejecutar un programa, desde su subcarpeta:

```
javac -encoding UTF-8 *.java
java NombreDeLaClasePrincipal
```

- `cap17/errorCompilacionTipos` **no compila a propósito**: ilustra un error de compilación por incompatibilidad de tipos.
- `cap21/proyectoDAOPostgres` y `cap21/proyectoSistema` necesitan el controlador JDBC de PostgreSQL en la ruta de clases (`java -cp ".;postgresql-42.7.4.jar" SistemaVentas` en Windows) y la base de datos creada con el guion del Listado 21.2 (`proyecto-integrador/inventario.sql`). Las pruebas `PruebasServicioVentas` se ejecutan sin base de datos, con `ProductoDAOMemoria`.
- `cap22/prestamoEquipos` necesita el mismo controlador para ejecutarse, una base de datos llamada `prestamos` creada con `prestamos.sql` y las variables de entorno `PRESTAMOS_USUARIO` y `PRESTAMOS_CLAVE`. `cap22/conciliacionPagos` se ejecuta en su propia carpeta, donde están `facturas.csv` y `banco.csv`.
- Los programas marcados como *Maven* requieren bibliotecas externas (Spring Boot, Gson, Eclipse Paho, Tess4J) declaradas en un archivo `pom.xml`, como explica el Capítulo 18; no se compilan con `javac` solo.

## Contenido

| Capítulo | Carpeta | Listado | Estado |
|---|---|---|---|
| 1 | `cap01/programaInteresSimpleJava` | Programa para calcular el interés (Java) | compila |
| 1 | `cap01/programaNotasJava` | Programa para procesar calificaciones (Java) | compila |
| 5 | `cap05/javaOOCalificaciones` | Resolución orientada a objetos del problema de calificaciones en Java | compila |
| 6 | `cap06/RegistroIngresoJavaMin` | Programa Java mínimo para registrar ingreso del personal (entrada por teclado) | compila |
| 7 | `cap07/cap07ConsultaIA` | Consulta a un modelo de lenguaje local mediante su API (Java) | compila |
| 8 | `cap08/promedioNValores` | Cálculo del promedio de N valores (Java) | compila |
| 8 | `cap08/ecuacionCuadratica` | Resolución de una ecuación cuadrática (Java) | compila |
| 8 | `cap08/ecuacionCuadraticaRI` | Resolución de una ecuación cuadrática con tratamiento de raíces complejas (Java) | compila |
| 8 | `cap08/palindromo` | Determinación de si una palabra es palíndroma (Java) | compila |
| 8 | `cap08/edadExacta` | Cálculo de la edad exacta a partir de la fecha de nacimiento (Java) | compila |
| 8 | `cap08/edadExactaVP` | Cálculo de la edad exacta con las clases LocalDate y Period (Java) | compila |
| 8 | `cap08/mcdEuclides` | Cálculo del máximo común divisor mediante el algoritmo de Euclides (Java) | compila |
| 8 | `cap08/mcm` | Cálculo del mínimo común múltiplo (Java) | compila |
| 10 | `cap10/cap10-multaBiblioteca` | Multa por retraso con selección simple, doble, encadenada y anidada (Java) | compila |
| 10 | `cap10/cap10-tarifaEnvio` | Tarifa de envío por zona con una expresión switch (Java) | compila |
| 12 | `cap12/listado013` | Ejercicio integrador en una sola función main (Java) | compila |
| 12 | `cap12/IntegradorFinanzasEstadistica` | Ejercicio integrador de análisis financiero-estadístico en una sola función main (Java) | compila |
| 12 | `cap12/IntegradorFacturacionAgua` | Facturación de consumo de agua por bloques (Java) | compila |
| 12 | `cap12/IntegradorCajero` | Simulación de un cajero automático (Java) | compila |
| 13 | `cap13/ejemploCompletoArreglo` | Ejemplo completo con arreglos unidimensionales (Java) | compila |
| 13 | `cap13/listado018` | Declaración y acceso básico a una matriz (Java) | compila |
| 13 | `cap13/listado019` | Representación conceptual de filas y columnas (Java) | compila |
| 13 | `cap13/listado020` | Recorrido de una matriz con ciclos anidados (Java) | compila |
| 13 | `cap13/listado021` | Definición de una estructura simple para representar un cliente (Java) | compila |
| 13 | `cap13/listado022` | Acceso y manipulación de campos en una estructura compuesta (Java) | compila |
| 13 | `cap13/listado023` | Validación de datos en una estructura compuesta (Java) | compila |
| 13 | `cap13/listado024` | Análisis de ventas mensuales en Java | compila |
| 13 | `cap13/listado025` | Matriz de ingresos por sucursal en Java | compila |
| 13 | `cap13/listado026` | Registro de clientes en Java usando record | compila |
| 13 | `cap13/listado027` | Archivo Cliente.java con la definición del record | compila |
| 13 | `cap13/listado028` | Archivo SistemaClientes.java que utiliza el record Cliente | compila |
| 13 | `cap13/listado029` | Cálculo del promedio, la varianza y la desviación estándar en Java | compila |
| 14 | `cap14/responsabilidadUnicaMetodos` | Separación de responsabilidades en métodos simples (Java) | compila |
| 14 | `cap14/definicionInvocacionMetodos` | Definición e invocación de métodos en Java | compila |
| 14 | `cap14/composicionRetornos` | Composición de métodos mediante retorno de valores (Java) | compila |
| 15 | `cap15/precondicionesPromedio` | Validación de precondiciones en un método de cálculo (Java) | compila |
| 15 | `cap15/retornoCompuesto` | Retorno compuesto mediante un objeto de resultado (Java) | compila |
| 15 | `cap15/documentacionMetodoJava` | Documentación técnica básica de un método en Java | compila |
| 16 | `cap16/claseInvariantes` | Clase Bicicleta con estado protegido (Java) | compila |
| 16 | `cap16/igualdadObjetos` | Igualdad de socios según su documento (Java) | compila |
| 16 | `cap16/relacionesObjetos` | Estación compuesta de anclajes que alojan bicicletas (Java) | compila |
| 16 | `cap16/herenciaBicicletas` | Bicicleta eléctrica como subclase de Bicicleta (Java) | compila |
| 16 | `cap16/composicionHerencia` | Registro que contiene un conjunto y delega en él (Java) | compila |
| 16 | `cap16/interfazTarifas` | Interfaz de tarifas y dos implementaciones (Java) | compila |
| 16 | `cap16/claseAbstracta` | Clase abstracta con la estructura común de los informes (Java) | compila |
| 16 | `cap16/tiposSellados` | Medios de pago como jerarquía sellada de registros (Java) | compila |
| 16 | `cap16/sistemaAlquiler` | Pruebas del servicio de alquiler (Java) | compila |
| 17 | `cap17/cajaNegraClasificacion` | Prueba básica de caja negra para un método de clasificación (Java) | compila |
| 17 | `cap17/seguimientoFlujoInterno` | Seguimiento del flujo interno mediante trazas temporales (Java) | compila |
| 17 | `cap17/errorCompilacionTipos` | Ejemplo de error de compilación por incompatibilidad de tipos (Java) | no compila (intencional) |
| 17 | `cap17/errorEjecucionRango` | Ejemplo de error de ejecución por acceso fuera de rango (Java) | compila |
| 17 | `cap17/errorLogicoPromedio` | Ejemplo de error lógico en el cálculo de un promedio (Java) | compila |
| 17 | `cap17/refactorizacionSinAlterar` | Refactorización sin alterar el comportamiento observable (Java) | compila |
| 17 | `cap17/eliminacionDuplicacion` | Eliminación de duplicación mediante extracción de método (Java) | compila |
| 18 | `cap18/secuenciaIntegracionJava` | Secuencia básica de integración en una aplicación académica (Java) | compila |
| 18 | `cap18/coordinacionModulosJava` | Coordinación entre módulos mediante una entidad compartida (Java) | compila |
| 18 | `cap18/validacionComportamientoConjunto` | Validación del comportamiento conjunto en una aplicación integrada (Java) | compila |
| 18 | `cap18/separacionLogicaDatos` | Separación entre datos de una entidad y lógica de procesamiento (Java) | compila |
| 18 | `cap18/pasoColeccionesJava` | Paso de colecciones entre módulos de una aplicación (Java) | compila |
| 18 | `cap18/persistenciaBasicaJava` | Persistencia básica de registros en un archivo de texto (Java) | compila |
| 18 | `cap18/mutabilidadControladaJava` | Mutabilidad controlada en una entidad compartida (Java) | compila |
| 18 | `cap18/integridadCompartidaJava` | Validación de integridad sobre datos compartidos (Java) | compila |
| 18 | `cap18/registroConsultaJava` | Registro y consulta de datos en una miniaplicación Java | compila |
| 18 | `cap18/procesamientoModularJava` | Procesamiento modular de información en una colección (Java) | compila |
| 18 | `cap18/consolidacionResultadosJava` | Consolidación de resultados en una miniaplicación integrada (Java) | compila |
| 18 | `cap18/javaProcesaJsonCalificaciones` | Programa en Java que lee el archivo JSON, procesa los datos y presenta resultados | Maven |
| 18 | `cap18/javaPostgreSQLCalificaciones` | Programa en Java que consulta PostgreSQL y procesa las calificaciones recuperadas | compila |
| 18 | `cap18/javaModeloCalificacionWs` | Modelo Java para representar los registros de la tabla calificaciones | compila |
| 18 | `cap18/javaRepositorioCalificacionWs` | Repositorio Java con JdbcTemplate para la tabla calificaciones | Maven |
| 18 | `cap18/javaServicioCalificacionWs` | Servicio Java para recuperar calificaciones y construir un resumen | Maven |
| 18 | `cap18/javaControladorCalificacionWs` | Controlador REST en Java para exponer las calificaciones mediante HTTP | Maven |
| 18 | `cap18/javaAplicacionPrincipalWs` | Clase principal para iniciar el servicio web en Java | Maven |
| 18 | `cap18/javaModeloEventoMqtt` | Modelo Java del evento de calificación publicado mediante MQTT | compila |
| 18 | `cap18/javaRepositorioEventoMqtt` | Repositorio Java que recupera calificaciones desde PostgreSQL para publicarlas como eventos | Maven |
| 18 | `cap18/javaPublicadorMqtt` | Publicador Java que envía eventos de calificaciones al broker MQTT | Maven |
| 18 | `cap18/mainExamenApi` | Clase principal para iniciar la API de procesamiento de exámenes (Java) | Maven |
| 18 | `cap18/javaStudentData` | Clase StudentData para almacenar los datos reconocidos del examen (Java) | Maven |
| 18 | `cap18/javaExamResponse` | Clase ExamResponse para representar la respuesta final de la API (Java) | Maven |
| 18 | `cap18/javaAnswerKeyService` | Servicio Java para almacenar claves de corrección y asignaturas | Maven |
| 18 | `cap18/javaOcrService` | Servicio Java para ejecutar OCR sobre la imagen del examen | Maven |
| 18 | `cap18/javaTextParsingUtil` | Utilidad Java para extraer campos del texto reconocido del examen | Maven |
| 18 | `cap18/javaExamProcessingService` | Servicio principal Java para procesar la imagen, extraer datos y calcular la nota | Maven |
| 18 | `cap18/javaExamController` | Controlador REST Java para recibir la imagen y devolver el resultado del examen | Maven |
| 18 | `cap18/cap18ServicioIA` | Servicio de IA como componente intercambiable (Java) | compila |
| 19 | `cap19/adivinarNumero` | Juego de consola: adivinar el número (Java) | compila |
| 19 | `cap19/piedraPapelTijera` | Juego de consola: piedra, papel o tijera (Java) | compila |
| 19 | `cap19/parOImpar` | Juego de consola: par o impar (Java) | compila |
| 19 | `cap19/caraOCruz` | Juego de consola: cara o cruz (Java) | compila |
| 19 | `cap19/dados` | Juego de consola: dados (Java) | compila |
| 19 | `cap19/generadorPalabrasAhorcado` | Generador del archivo de palabras para el ahorcado (Java) | compila |
| 19 | `cap19/ahorcado` | Juego de consola: el ahorcado (Java) | compila |
| 19 | `cap19/tresEnRaya` | Juego de consola: tres en raya con puntuaciones persistentes (Java) | compila |
| 19 | `cap19/damas` | Juego de consola: damas con puntuaciones persistentes (Java) | compila |
| 21 | `cap21/proyectoProducto` | Clase Producto del sistema de inventario y ventas (Java) | compila |
| 21 | `cap21/proyectoDAO` | Interfaz ProductoDAO de acceso a datos (Java) | compila |
| 21 | `cap21/proyectoDAOPostgres` | Implementación de ProductoDAO para PostgreSQL con JDBC (Java) | compila |
| 21 | `cap21/proyectoServicio` | Clase ServicioVentas con las reglas del negocio (Java) | compila |
| 21 | `cap21/proyectoVista` | Clase VistaConsola, responsable de la entrada y la salida (Java) | compila |
| 21 | `cap21/proyectoControlador` | Clase ControladorVentas, que coordina la vista con el modelo (Java) | compila |
| 21 | `cap21/proyectoSistema` | Clase SistemaVentas, que ensambla el sistema (Java) | compila |
| 21 | `cap21/proyectoDAOMemoria` | Implementación en memoria de ProductoDAO para las pruebas (Java) | compila |
| 21 | `cap21/proyectoPruebas` | Pruebas automatizadas de las reglas del negocio (Java) | compila |
| 22 | `cap22/repartoCuenta` | Ejercicio 1: reparto exacto de una cuenta entre varias personas (Java) | compila |
| 22 | `cap22/tarifaEstacionamiento` | Ejercicio 2: tarifa de estacionamiento con gracia, fracciones y tope diario (Java) | compila |
| 22 | `cap22/validadorIsbn` | Ejercicio 3: validación del dígito de control de un ISBN (Java) | compila |
| 22 | `cap22/tablaAmortizacion` | Ejercicio 4: tabla de pagos de un préstamo con cuota fija (Java) | compila |
| 22 | `cap22/tramaSensor` | Ejercicio 5: decodificación de una trama de 16 bits (Java) | compila |
| 22 | `cap22/compresionSeries` | Ejercicio 6: compresión y recuperación de un texto por longitud de series (Java) | compila |
| 22 | `cap22/frecuenciaPalabras` | Ejercicio 7: recuento de las palabras más frecuentes de un texto (Java) | compila |
| 22 | `cap22/verificadorDelimitadores` | Ejercicio 8: comprobación de delimitadores mediante una pila (Java) | compila |
| 22 | `cap22/asientosContiguos` | Ejercicio 9: búsqueda de asientos contiguos cercanos al centro (Java) | compila |
| 22 | `cap22/informeParadigmas` | Ejercicio 10: informe de ventas en tres paradigmas (Java) | compila |
| 22 | `cap22/certificadoAsistencia` | Ejercicio 11: método recibido con defectos y versión corregida (Java) | compila |
| 22 | `cap22/simulacionCajas` | Ejercicio 12: simulación de la espera según el número de cajas (Java) | compila |
| 22 | `cap22/evaluadorExpresiones` | Ejercicio 13: evaluador de expresiones aritméticas con dos pilas y sus pruebas (Java) | compila |
| 22 | `cap22/conciliacionPagos` | Ejercicio 14: conciliación de facturas y pagos leídos de archivos (Java) | compila |
| 22 | `cap22/planificadorTareas` | Ejercicio 15: planificación de tareas con orden topológico y camino crítico (Java) | compila |
| 22 | `cap22/servicioPedidos` | Ejercicio 16: servicio web de consulta de pedidos y su cliente (Java) | compila |
| 22 | `cap22/prestamoEquipos` | Ejercicio 17: préstamo de equipos con transacciones en PostgreSQL y sus pruebas (Java) | compila |
| 22 | `cap22/reservasSalas` | Ejercicio 18: sistema de reservas de salas y sus pruebas (Java) | compila |

Resumen: 104 programas compilan, 15 requieren Maven y 1 no compila de forma intencional.
