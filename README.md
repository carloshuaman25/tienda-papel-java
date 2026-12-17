# Tienda 1.0 — Sistema de ventas de papel higiénico

Aplicación de escritorio en **Java (Swing)** para gestionar las ventas de una tienda de papel higiénico: registra ventas con descuentos por cantidad, obsequios y un premio sorpresa, y guarda todo en una base de datos **SQLite** para que la información se conserve al cerrar el programa.

Proyecto académico desarrollado como práctica de programación, y mejorado de forma incremental (validaciones, persistencia, jornadas, historial y exportación).

## Capturas de pantalla

**-> Ventana principal del programa**

![Ventana principal](docs/capturas/principal.png)

**-> Ventana de la realización de una venta**

![Venta nueva](docs/capturas/venta.png)

**-> Ventana del reporte de ventas**

![Reporte de ventas](docs/capturas/venta_reporte.png)

**-> Ventana del historial de todas las jornadas**

![Historial de jornadas](docs/capturas/jornada_historial.png)

**-> Ventana actualizada del inicio**

![Ventana principal actualizada](docs/capturas/actual_principal.png)

## Características

- **Venta de paquetes** de 5 modelos, con cálculo automático de importe, descuento, importe a pagar y vuelto.
- **Descuento por cantidad** en cuatro tramos (1–5, 6–10, 11–15 y más de 15 paquetes), configurable.
- **Obsequio** cuando la compra alcanza una cantidad mínima, configurable.
- **Premio sorpresa** para el cliente cuyo número coincide con el configurado.
- **Cantidad óptima de ventas**: el panel de inicio y el reporte muestran el avance hacia esa meta.
- **Mantenimiento de modelos**: consultar, listar y modificar suavidad, hojas, tamaño y precio.
- **Reportes** de modelos y de ventas, con totales, promociones entregadas y paquetes por modelo.
- **Jornadas**: se puede cerrar una jornada e iniciar otra; el número de cliente se reinicia y las ventas anteriores quedan guardadas como historial.
- **Historial de jornadas**: resumen general y detalle por jornada, con fecha y hora de cada venta.
- **Exportación** de reportes a `.txt` y de ventas a `.csv` (se abre en Excel).
- **Persistencia en SQLite**: precios, configuración, contador de clientes y ventas se conservan entre sesiones.
- **Validaciones** de datos en todos los formularios.

## Tecnologías

| | |
|---|---|
| Lenguaje | Java 8 o superior |
| Interfaz | Java Swing (diseñada con WindowBuilder) |
| Base de datos | SQLite mediante JDBC ([sqlite-jdbc](https://github.com/xerial/sqlite-jdbc)) |
| IDE | Eclipse |

## Cómo ejecutarlo

### Opción 1: el archivo `.jar`
1. Instala Java 8 o superior.
2. Descarga `TiendaPapel.jar` desde la sección **Releases** de este repositorio.
3. Haz doble clic, o ejecuta en una consola:
   ```
   java -jar TiendaPapel.jar
   ```

### Opción 2: desde Eclipse
1. `File > Import > General > Existing Projects into Workspace` y selecciona la carpeta del proyecto.
2. Comprueba que `lib/sqlite-jdbc-3.46.1.3.jar` está en el *Build Path*.
3. Ejecuta `src/ventas/Parte_ventas.java`.

## Dónde se guardan los datos

La base de datos se crea automáticamente la primera vez, en la carpeta del usuario:

```
<carpeta de usuario>/TiendaPapel/tienda.db
```

Para empezar desde cero, cierra el programa y borra ese archivo. Si el programa se abre con una base de una versión anterior, la actualiza sola.

## Estructura del proyecto

```
src/ventas/
├── Parte_ventas.java                  Ventana principal y datos compartidos
├── PanelInicio.java                   Panel de resumen de la jornada
├── Venta.java                         Entidad de una venta
├── BaseDatos.java                     Acceso a SQLite (cargar y guardar)
├── VentanaDialogoVender.java          Registro de ventas
├── VentanaDialogoHistorial.java       Historial por jornada y exportación
├── VentanaDialogoGenerarReportes.java Reportes
├── VentanaDialogoConsultar/Listar/ModificarModelo.java
└── VentanaDialogoConfigurar*.java     Descuentos, obsequio, premio, cantidad óptima
lib/                                   Driver JDBC de SQLite
```

## Qué aprendí

- Diseñar una aplicación con varias ventanas en Swing y compartir datos entre ellas.
- Validar entradas del usuario y manejar errores de forma clara.
- Usar JDBC con SQLite: crear tablas, transacciones, consultas con parámetros y **migración de una base existente** sin perder datos.
- Empaquetar un `.jar` ejecutable con dependencias y resolver incompatibilidades de versión de Java.
- Generar archivos CSV seguros (escapado de comas y comillas, codificación UTF-8 para Excel).

## Limitaciones y mejoras futuras

Soy consciente de los puntos que se pueden mejorar:

- La lógica de negocio (descuentos, obsequio, premio) está dentro de las ventanas; lo ideal es separarla en clases propias para poder probarla con **JUnit**.
- Los datos compartidos usan variables estáticas en `Parte_ventas`.
- Los nombres de los modelos están repetidos en varios combos y no se pueden renombrar desde la interfaz.
- Los importes usan `double`; para dinero es preferible `BigDecimal`.
- No hay pruebas automatizadas todavía.

## English summary

**Tienda 1.0** is a Java Swing desktop application that manages sales for a toilet paper store. It supports quantity-based discounts, gifts and a surprise prize, and persists data in SQLite via JDBC (models, settings, customer counter and sales). It also provides sales sessions ("jornadas") with a history view, `.txt`/`.csv` exports, and ships as a runnable JAR (Java 8+). Run it with `java -jar TiendaPapel.jar`; data is stored in `~/TiendaPapel/tienda.db`.

## Licencia

Distribuido bajo la licencia MIT. Consulta el archivo [LICENSE](LICENSE) para más información.

El proyecto incluye el driver [sqlite-jdbc](https://github.com/xerial/sqlite-jdbc), que tiene su propia licencia.

## Proyecto relacionado
[Análisis de ventas de Tienda 1.0](https://github.com/carloshuaman25/tienda-ventas-analisis): flujo en Python y dashboard en Power BI sobre las ventas que exporta esta aplicación.

## Autor

**Carlos Antonio Huaman Pomiano** — estudiante de Ingeniería de Sistemas  
[LinkedIn](https://www.linkedin.com/in/carlosantonioh) · [GitHub](https://github.com/carloshuaman25)
