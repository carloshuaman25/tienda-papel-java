package ventas;

import java.awt.Component;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

/**
 * Se encarga de guardar y leer los datos de la tienda en SQLite.
 * Las ventanas siguen usando las variables de Parte_ventas; esta clase
 * solo las llena al iniciar y guarda los cambios cuando se le pide.
 */
public class BaseDatos {

	// La base de datos vive siempre en la carpeta del usuario:
	// (por ejemplo, Mi usuario/TiendaPapel/tienda.db), sin importar
	// desde dónde se ejecute el programa.
	private static final File CARPETA =
			new File(System.getProperty("user.home"), "TiendaPapel");
	private static final File ARCHIVO = new File(CARPETA, "tienda.db");
	private static final String URL = "jdbc:sqlite:" + ARCHIVO.getAbsolutePath();

	public static String getRutaBaseDatos() {
		return ARCHIVO.getAbsolutePath();
	}

	// Crea la carpeta y, si existe una tienda.db antigua junto al programa
	// (versión anterior), la copia a la carpeta nueva la primera vez.
	private static void prepararArchivo() {
		try {
			Files.createDirectories(CARPETA.toPath());
			File antigua = new File("tienda.db");
			if (!ARCHIVO.exists() && antigua.isFile()) {
				Files.copy(antigua.toPath(), ARCHIVO.toPath());
				System.out.println("Base de datos anterior copiada a " + ARCHIVO.getAbsolutePath());
			}
		} catch (IOException e) {
			error("preparar la carpeta de la base de datos (" + CARPETA.getAbsolutePath() + ")", e);
		}
	}

	// Número de la jornada en curso (cada jornada guarda sus propias ventas)
	private static int jornadaActual = 1;

	public static int getJornadaActual() {
		return jornadaActual;
	}

	private static Connection conectar() throws SQLException {
		return DriverManager.getConnection(URL);
	}

	// ------------------------------------------------------------
	// Inicio: crea las tablas, y carga o guarda los datos iniciales
	// ------------------------------------------------------------
	public static void iniciar() {
		prepararArchivo();
		try (Connection cn = conectar(); Statement st = cn.createStatement()) {

			st.executeUpdate(
				"CREATE TABLE IF NOT EXISTS modelo ("
				+ "indice INTEGER PRIMARY KEY, "
				+ "nombre TEXT NOT NULL, "
				+ "suavidad TEXT NOT NULL, "
				+ "hojas INTEGER NOT NULL, "
				+ "tamano TEXT NOT NULL, "
				+ "precio REAL NOT NULL)");

			st.executeUpdate(
				"CREATE TABLE IF NOT EXISTS configuracion ("
				+ "clave TEXT PRIMARY KEY, "
				+ "valor TEXT NOT NULL)");

			st.executeUpdate(
				"CREATE TABLE IF NOT EXISTS venta ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
				+ "numero_cliente INTEGER NOT NULL, "
				+ "modelo TEXT NOT NULL, "
				+ "cantidad INTEGER NOT NULL, "
				+ "precio_unitario REAL NOT NULL, "
				+ "importe_compra REAL NOT NULL, "
				+ "importe_descuento REAL NOT NULL, "
				+ "importe_pagar REAL NOT NULL, "
				+ "efectivo REAL NOT NULL, "
				+ "vuelto REAL NOT NULL, "
				+ "obsequio TEXT, "
				+ "premio_sorpresa TEXT, "
				+ "fecha TEXT DEFAULT CURRENT_TIMESTAMP, "
				+ "jornada INTEGER NOT NULL DEFAULT 1)");

			// Bases creadas antes de existir las jornadas: se agrega la columna
			boolean tieneJornada = false;
			try (ResultSet rs = st.executeQuery("PRAGMA table_info(venta)")) {
				while (rs.next()) {
					if ("jornada".equals(rs.getString("name"))) {
						tieneJornada = true;
					}
				}
			}
			if (!tieneJornada) {
				st.executeUpdate("ALTER TABLE venta ADD COLUMN jornada INTEGER NOT NULL DEFAULT 1");
			}

			boolean primeraVez;
			try (ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM modelo")) {
				primeraVez = rs.next() && rs.getInt(1) == 0;
			}

			if (primeraVez) {
				// Base nueva: se guardan los valores iniciales de Parte_ventas
				guardarModelos();
				guardarConfiguracion();
			} else {
				cargarModelos(cn);
				cargarConfiguracion(cn);
				cargarVentas(cn);
			}

		} catch (Exception e) {
			error("iniciar", e);
		}
	}

	// ------------------------------------------------------------
	// Guardar
	// ------------------------------------------------------------
	public static void guardarModelos() {
		String[] nombres = { Parte_ventas.modelo0, Parte_ventas.modelo1,
				Parte_ventas.modelo2, Parte_ventas.modelo3, Parte_ventas.modelo4 };
		String[] suavidades = { Parte_ventas.suavidad0, Parte_ventas.suavidad1,
				Parte_ventas.suavidad2, Parte_ventas.suavidad3, Parte_ventas.suavidad4 };
		int[] hojas = { Parte_ventas.hojas0, Parte_ventas.hojas1,
				Parte_ventas.hojas2, Parte_ventas.hojas3, Parte_ventas.hojas4 };
		String[] tamanos = { Parte_ventas.tamaño0, Parte_ventas.tamaño1,
				Parte_ventas.tamaño2, Parte_ventas.tamaño3, Parte_ventas.tamaño4 };
		double[] precios = { Parte_ventas.precio0, Parte_ventas.precio1,
				Parte_ventas.precio2, Parte_ventas.precio3, Parte_ventas.precio4 };

		String sql = "INSERT OR REPLACE INTO modelo "
				+ "(indice, nombre, suavidad, hojas, tamano, precio) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection cn = conectar()) {
			cn.setAutoCommit(false);
			try (PreparedStatement ps = cn.prepareStatement(sql)) {
				for (int i = 0; i < 5; i++) {
					ps.setInt(1, i);
					ps.setString(2, nombres[i]);
					ps.setString(3, suavidades[i]);
					ps.setInt(4, hojas[i]);
					ps.setString(5, tamanos[i]);
					ps.setDouble(6, precios[i]);
					ps.executeUpdate();
				}
				cn.commit();
			} catch (SQLException e) {
				cn.rollback();
				throw e;
			}
		} catch (SQLException e) {
			error("guardar los modelos", e);
		}
	}

	// Guarda descuentos, obsequio, premio, cantidad óptima y contador
	public static void guardarConfiguracion() {
		Map<String, String> datos = new HashMap<String, String>();
		datos.put("porcentaje1", String.valueOf(Parte_ventas.porcentaje1));
		datos.put("porcentaje2", String.valueOf(Parte_ventas.porcentaje2));
		datos.put("porcentaje3", String.valueOf(Parte_ventas.porcentaje3));
		datos.put("porcentaje4", String.valueOf(Parte_ventas.porcentaje4));
		datos.put("cantidad_optima", String.valueOf(Parte_ventas.cantidadOptimaPaquetes));
		datos.put("cantidad_minima", String.valueOf(Parte_ventas.cantidadMinimaPaquetes));
		datos.put("obsequio", Parte_ventas.obsequio);
		datos.put("numero_cliente_sorpresa", String.valueOf(Parte_ventas.numeroClienteSorpresa));
		datos.put("premio_sorpresa", Parte_ventas.premioSorpresa);
		datos.put("contador", String.valueOf(Parte_ventas.cont));
		datos.put("jornada", String.valueOf(jornadaActual));

		String sql = "INSERT OR REPLACE INTO configuracion (clave, valor) VALUES (?, ?)";

		try (Connection cn = conectar()) {
			cn.setAutoCommit(false);
			try (PreparedStatement ps = cn.prepareStatement(sql)) {
				for (Map.Entry<String, String> d : datos.entrySet()) {
					ps.setString(1, d.getKey());
					ps.setString(2, d.getValue());
					ps.executeUpdate();
				}
				cn.commit();
			} catch (SQLException e) {
				cn.rollback();
				throw e;
			}
		} catch (SQLException e) {
			error("guardar la configuración", e);
		}
	}

	public static void guardarVenta(Venta v) {
		String sql = "INSERT INTO venta (numero_cliente, modelo, cantidad, "
				+ "precio_unitario, importe_compra, importe_descuento, "
				+ "importe_pagar, efectivo, vuelto, obsequio, premio_sorpresa, jornada) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection cn = conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
			ps.setInt(1, v.getNumeroCliente());
			ps.setString(2, v.getModelo());
			ps.setInt(3, v.getCantidad());
			ps.setDouble(4, v.getPrecioUnitario());
			ps.setDouble(5, v.getImporteCompra());
			ps.setDouble(6, v.getImporteDescuento());
			ps.setDouble(7, v.getImportePagar());
			ps.setDouble(8, v.getEfectivo());
			ps.setDouble(9, v.getVuelto());
			ps.setString(10, v.getObsequio());
			ps.setString(11, v.getPremioSorpresa());
			ps.setInt(12, jornadaActual);
			ps.executeUpdate();
		} catch (SQLException e) {
			error("guardar la venta", e);
		}
	}

	// ------------------------------------------------------------
	// Cargar
	// ------------------------------------------------------------
	private static void cargarModelos(Connection cn) throws SQLException {
		try (Statement st = cn.createStatement();
				ResultSet rs = st.executeQuery(
					"SELECT indice, nombre, suavidad, hojas, tamano, precio "
					+ "FROM modelo ORDER BY indice")) {
			while (rs.next()) {
				String nombre = rs.getString("nombre");
				String suavidad = rs.getString("suavidad");
				int hojas = rs.getInt("hojas");
				String tamano = rs.getString("tamano");
				double precio = rs.getDouble("precio");

				switch (rs.getInt("indice")) {
				case 0:
					Parte_ventas.modelo0 = nombre;
					Parte_ventas.suavidad0 = suavidad;
					Parte_ventas.hojas0 = hojas;
					Parte_ventas.tamaño0 = tamano;
					Parte_ventas.precio0 = precio;
					break;
				case 1:
					Parte_ventas.modelo1 = nombre;
					Parte_ventas.suavidad1 = suavidad;
					Parte_ventas.hojas1 = hojas;
					Parte_ventas.tamaño1 = tamano;
					Parte_ventas.precio1 = precio;
					break;
				case 2:
					Parte_ventas.modelo2 = nombre;
					Parte_ventas.suavidad2 = suavidad;
					Parte_ventas.hojas2 = hojas;
					Parte_ventas.tamaño2 = tamano;
					Parte_ventas.precio2 = precio;
					break;
				case 3:
					Parte_ventas.modelo3 = nombre;
					Parte_ventas.suavidad3 = suavidad;
					Parte_ventas.hojas3 = hojas;
					Parte_ventas.tamaño3 = tamano;
					Parte_ventas.precio3 = precio;
					break;
				case 4:
					Parte_ventas.modelo4 = nombre;
					Parte_ventas.suavidad4 = suavidad;
					Parte_ventas.hojas4 = hojas;
					Parte_ventas.tamaño4 = tamano;
					Parte_ventas.precio4 = precio;
					break;
				default:
					break;
				}
			}
		}
	}

	private static void cargarConfiguracion(Connection cn) throws SQLException {
		Map<String, String> datos = new HashMap<String, String>();
		try (Statement st = cn.createStatement();
				ResultSet rs = st.executeQuery("SELECT clave, valor FROM configuracion")) {
			while (rs.next()) {
				datos.put(rs.getString("clave"), rs.getString("valor"));
			}
		}

		// Si falta algún dato, se conserva el valor que ya tiene Parte_ventas
		if (datos.containsKey("porcentaje1"))
			Parte_ventas.porcentaje1 = Double.parseDouble(datos.get("porcentaje1"));
		if (datos.containsKey("porcentaje2"))
			Parte_ventas.porcentaje2 = Double.parseDouble(datos.get("porcentaje2"));
		if (datos.containsKey("porcentaje3"))
			Parte_ventas.porcentaje3 = Double.parseDouble(datos.get("porcentaje3"));
		if (datos.containsKey("porcentaje4"))
			Parte_ventas.porcentaje4 = Double.parseDouble(datos.get("porcentaje4"));
		if (datos.containsKey("cantidad_optima"))
			Parte_ventas.cantidadOptimaPaquetes = Integer.parseInt(datos.get("cantidad_optima"));
		if (datos.containsKey("cantidad_minima"))
			Parte_ventas.cantidadMinimaPaquetes = Integer.parseInt(datos.get("cantidad_minima"));
		if (datos.containsKey("obsequio"))
			Parte_ventas.obsequio = datos.get("obsequio");
		if (datos.containsKey("numero_cliente_sorpresa"))
			Parte_ventas.numeroClienteSorpresa = Integer.parseInt(datos.get("numero_cliente_sorpresa"));
		if (datos.containsKey("premio_sorpresa"))
			Parte_ventas.premioSorpresa = datos.get("premio_sorpresa");
		if (datos.containsKey("contador"))
			Parte_ventas.cont = Integer.parseInt(datos.get("contador"));
		if (datos.containsKey("jornada"))
			jornadaActual = Integer.parseInt(datos.get("jornada"));
	}

	private static void cargarVentas(Connection cn) throws SQLException {
		Parte_ventas.ventas.clear();
		// Solo se cargan las ventas de la jornada en curso
		try (PreparedStatement ps = cn.prepareStatement(
				"SELECT * FROM venta WHERE jornada = ? ORDER BY id")) {
			ps.setInt(1, jornadaActual);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Parte_ventas.ventas.add(new Venta(
						rs.getInt("numero_cliente"),
						rs.getString("modelo"),
						rs.getInt("cantidad"),
						rs.getDouble("precio_unitario"),
						rs.getDouble("importe_compra"),
						rs.getDouble("importe_descuento"),
						rs.getDouble("importe_pagar"),
						rs.getDouble("efectivo"),
						rs.getDouble("vuelto"),
						rs.getString("obsequio"),
						rs.getString("premio_sorpresa")));
			}
		}
	}

	// ------------------------------------------------------------
	// Historial (solo lectura)
	// ------------------------------------------------------------

	// Números de todas las jornadas con ventas, más la jornada en curso
	public static List<Integer> listarJornadas() {
		List<Integer> jornadas = new ArrayList<Integer>();
		try (Connection cn = conectar();
				Statement st = cn.createStatement();
				ResultSet rs = st.executeQuery(
					"SELECT DISTINCT jornada FROM venta ORDER BY jornada")) {
			while (rs.next()) {
				jornadas.add(rs.getInt(1));
			}
		} catch (SQLException e) {
			error("leer las jornadas", e);
		}
		if (!jornadas.contains(jornadaActual)) {
			jornadas.add(jornadaActual);
		}
		return jornadas;
	}

	// Ventas de una jornada, en el orden en que se registraron
	public static List<Venta> ventasDeJornada(int jornada) {
		List<Venta> lista = new ArrayList<Venta>();
		try (Connection cn = conectar();
				PreparedStatement ps = cn.prepareStatement(
					"SELECT * FROM venta WHERE jornada = ? ORDER BY id")) {
			ps.setInt(1, jornada);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(new Venta(
						rs.getInt("numero_cliente"),
						rs.getString("modelo"),
						rs.getInt("cantidad"),
						rs.getDouble("precio_unitario"),
						rs.getDouble("importe_compra"),
						rs.getDouble("importe_descuento"),
						rs.getDouble("importe_pagar"),
						rs.getDouble("efectivo"),
						rs.getDouble("vuelto"),
						rs.getString("obsequio"),
						rs.getString("premio_sorpresa")));
			}
		} catch (SQLException e) {
			error("leer las ventas de la jornada", e);
		}
		return lista;
	}

	// Fecha y hora (hora local) de cada venta, en el mismo orden que ventasDeJornada
	public static List<String> fechasDeJornada(int jornada) {
		List<String> lista = new ArrayList<String>();
		try (Connection cn = conectar();
				PreparedStatement ps = cn.prepareStatement(
					"SELECT datetime(fecha, 'localtime') FROM venta "
					+ "WHERE jornada = ? ORDER BY id")) {
			ps.setInt(1, jornada);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				lista.add(rs.getString(1));
			}
		} catch (SQLException e) {
			error("leer las fechas de la jornada", e);
		}
		return lista;
	}

	public static boolean esJornadaActual(int jornada) {
		return jornada == jornadaActual;
	}

	// ------------------------------------------------------------
	// Nueva jornada: el contador vuelve a 0 y las ventas anteriores
	// quedan guardadas como historial en la base de datos
	// ------------------------------------------------------------
	public static void nuevaJornada(Component padre) {
		if (Parte_ventas.ventas.isEmpty() && Parte_ventas.cont == 0) {
			JOptionPane.showMessageDialog(
				padre,
				"La jornada " + jornadaActual + " aún no tiene ventas.\n"
				+ "No es necesario iniciar una nueva.",
				"Nueva jornada",
				JOptionPane.INFORMATION_MESSAGE
			);
			return;
		}

		int respuesta = JOptionPane.showConfirmDialog(
			padre,
			"Se cerrará la jornada " + jornadaActual + " ("
			+ Parte_ventas.ventas.size() + " ventas).\n"
			+ "Las ventas quedarán guardadas como historial y el número de cliente\n"
			+ "volverá a empezar desde 1. Los modelos y la configuración se mantienen.\n\n"
			+ "¿Desea iniciar una nueva jornada?",
			"Nueva jornada",
			JOptionPane.YES_NO_OPTION,
			JOptionPane.QUESTION_MESSAGE
		);

		if (respuesta != JOptionPane.YES_OPTION) {
			return;
		}

		jornadaActual++;
		Parte_ventas.cont = 0;
		Parte_ventas.ventas.clear();
		guardarConfiguracion();

		JOptionPane.showMessageDialog(
			padre,
			"Se inició la jornada " + jornadaActual + ".",
			"Nueva jornada",
			JOptionPane.INFORMATION_MESSAGE
		);
	}

	// ------------------------------------------------------------
	// Errores
	// ------------------------------------------------------------
	private static void error(String accion, Exception e) {
		e.printStackTrace();
		JOptionPane.showMessageDialog(
			null,
			"No se pudo " + accion + " en la base de datos.\n" + e.getMessage(),
			"Base de datos",
			JOptionPane.ERROR_MESSAGE
		);
	}
}
