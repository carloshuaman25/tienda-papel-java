package ventas;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Muestra el historial de ventas guardado en la base de datos,
 * por jornada. No modifica ningún dato.
 */
public class VentanaDialogoHistorial extends JDialog {

	private static final long serialVersionUID = 1L;

	private DecimalFormat formatoDinero = new DecimalFormat("0.00");

	private JComboBox<String> cboJornada;
	private JTextArea txtReporte;
	private List<Integer> jornadas;

	public VentanaDialogoHistorial() {
		setTitle("Historial de jornadas");
		setModal(true);
		setBounds(100, 100, 720, 440);
		getContentPane().setLayout(new BorderLayout());

		// Parte superior: selector de jornada
		JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		panelSuperior.setBorder(new EmptyBorder(0, 10, 0, 10));
		panelSuperior.add(new JLabel("Ver"));

		jornadas = BaseDatos.listarJornadas();
		cboJornada = new JComboBox<String>();
		cboJornada.addItem("Resumen de todas las jornadas");
		for (int j : jornadas) {
			String texto = "Jornada " + j;
			if (BaseDatos.esJornadaActual(j)) {
				texto += " (en curso)";
			}
			cboJornada.addItem(texto);
		}
		cboJornada.addActionListener(e -> mostrarReporte());
		panelSuperior.add(cboJornada);
		getContentPane().add(panelSuperior, BorderLayout.NORTH);

		// Centro: reporte
		txtReporte = new JTextArea();
		txtReporte.setEditable(false);
		txtReporte.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		JScrollPane scroll = new JScrollPane(txtReporte);
		scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scroll.setBorder(new EmptyBorder(0, 10, 0, 10));
		getContentPane().add(scroll, BorderLayout.CENTER);

		// Parte inferior: botón cerrar
		JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		JButton btnGuardarTxt = new JButton("Guardar reporte (.txt)");
		btnGuardarTxt.addActionListener(e -> guardarReporteTxt());
		panelInferior.add(btnGuardarTxt);
		JButton btnExportarCsv = new JButton("Exportar ventas (.csv)");
		btnExportarCsv.addActionListener(e -> exportarVentasCsv());
		panelInferior.add(btnExportarCsv);
		JButton btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(e -> dispose());
		panelInferior.add(btnCerrar);
		getContentPane().add(panelInferior, BorderLayout.SOUTH);

		mostrarReporte();
	}

	private void mostrarReporte() {
		int indice = cboJornada.getSelectedIndex();
		if (indice <= 0) {
			txtReporte.setText(resumenGeneral());
		} else {
			txtReporte.setText(detalleJornada(jornadas.get(indice - 1)));
		}
		txtReporte.setCaretPosition(0);
	}


	// ------------------------------------------------------------
	// Exportar
	// ------------------------------------------------------------
	private void guardarReporteTxt() {
		int indice = cboJornada.getSelectedIndex();
		String sugerido = indice <= 0
				? "resumen_jornadas.txt"
				: "jornada_" + jornadas.get(indice - 1) + ".txt";
		guardarArchivo(sugerido, "Archivo de texto (*.txt)", "txt", txtReporte.getText());
	}

	private void exportarVentasCsv() {
		int indice = cboJornada.getSelectedIndex();
		String sugerido = indice <= 0
				? "ventas_todas_las_jornadas.csv"
				: "ventas_jornada_" + jornadas.get(indice - 1) + ".csv";
		guardarArchivo(sugerido, "Archivo CSV (*.csv)", "csv", construirCsv());
	}

	// Pide dónde guardar y escribe el archivo
	private void guardarArchivo(String nombreSugerido, String descripcion,
			String extension, String contenido) {
		JFileChooser selector = new JFileChooser();
		selector.setDialogTitle("Guardar archivo");
		selector.setFileFilter(new FileNameExtensionFilter(descripcion, extension));
		selector.setSelectedFile(new File(nombreSugerido));

		if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
			return;
		}

		File archivo = selector.getSelectedFile();
		if (!archivo.getName().toLowerCase().endsWith("." + extension)) {
			archivo = new File(archivo.getParentFile(), archivo.getName() + "." + extension);
		}

		if (archivo.exists()) {
			int respuesta = JOptionPane.showConfirmDialog(
				this,
				"El archivo ya existe.\n¿Desea reemplazarlo?",
				"Guardar archivo",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE
			);
			if (respuesta != JOptionPane.YES_OPTION) {
				return;
			}
		}

		try {
			escribir(archivo, contenido);
			JOptionPane.showMessageDialog(
				this,
				"Archivo guardado en:\n" + archivo.getAbsolutePath(),
				"Guardar archivo",
				JOptionPane.INFORMATION_MESSAGE
			);
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(
				this,
				"No se pudo guardar el archivo.\n" + ex.getMessage(),
				"Guardar archivo",
				JOptionPane.ERROR_MESSAGE
			);
		}
	}

	// UTF-8 con marca BOM, para que Excel y el Bloc de notas lean bien ñ y tildes
	static void escribir(File archivo, String contenido) throws IOException {
		byte[] texto = contenido.getBytes(StandardCharsets.UTF_8);
		byte[] datos = new byte[texto.length + 3];
		datos[0] = (byte) 0xEF;
		datos[1] = (byte) 0xBB;
		datos[2] = (byte) 0xBF;
		System.arraycopy(texto, 0, datos, 3, texto.length);
		Files.write(archivo.toPath(), datos);
	}

	// CSV con las ventas de la jornada elegida (o de todas si se ve el resumen)
	String construirCsv() {
		List<Integer> seleccion = new ArrayList<Integer>();
		int indice = cboJornada.getSelectedIndex();
		if (indice <= 0) {
			seleccion.addAll(jornadas);
		} else {
			seleccion.add(jornadas.get(indice - 1));
		}

		StringBuilder csv = new StringBuilder();
		csv.append("jornada,fecha_hora,cliente,modelo,cantidad,precio_unitario,"
				+ "importe_compra,descuento,importe_pagar,efectivo,vuelto,"
				+ "obsequio,premio_sorpresa\r\n");

		for (int j : seleccion) {
			List<Venta> ventas = BaseDatos.ventasDeJornada(j);
			List<String> fechas = BaseDatos.fechasDeJornada(j);
			for (int i = 0; i < ventas.size(); i++) {
				Venta v = ventas.get(i);
				csv.append(j).append(',');
				csv.append(campo(i < fechas.size() ? fechas.get(i) : "")).append(',');
				csv.append(v.getNumeroCliente()).append(',');
				csv.append(campo(v.getModelo())).append(',');
				csv.append(v.getCantidad()).append(',');
				csv.append(numero(v.getPrecioUnitario())).append(',');
				csv.append(numero(v.getImporteCompra())).append(',');
				csv.append(numero(v.getImporteDescuento())).append(',');
				csv.append(numero(v.getImportePagar())).append(',');
				csv.append(numero(v.getEfectivo())).append(',');
				csv.append(numero(v.getVuelto())).append(',');
				csv.append(campo(v.getObsequio())).append(',');
				csv.append(campo(v.getPremioSorpresa())).append("\r\n");
			}
		}
		return csv.toString();
	}

	// Números siempre con punto decimal y 2 decimales
	private String numero(double valor) {
		return String.format(Locale.ROOT, "%.2f", valor);
	}

	// Texto seguro para CSV: comillas si hace falta y sin fórmulas de Excel
	private String campo(String texto) {
		if (texto == null) {
			return "";
		}
		if (!texto.isEmpty() && "=+-@".indexOf(texto.charAt(0)) >= 0) {
			texto = "'" + texto;
		}
		if (texto.contains(",") || texto.contains("\"") || texto.contains("\n")) {
			texto = "\"" + texto.replace("\"", "\"\"") + "\"";
		}
		return texto;
	}

	// ------------------------------------------------------------
	// Resumen de todas las jornadas
	// ------------------------------------------------------------
	private String resumenGeneral() {
		StringBuilder r = new StringBuilder();
		r.append("RESUMEN DE TODAS LAS JORNADAS\n");
		r.append("----------------------------------------------------------------\n");
		r.append(String.format("%-18s %-20s %7s %9s %12s%n",
				"Jornada", "Inicio", "Ventas", "Paquetes", "Total (S/)"));

		int totalVentas = 0;
		int totalPaquetes = 0;
		double totalImporte = 0;

		for (int j : jornadas) {
			List<Venta> ventas = BaseDatos.ventasDeJornada(j);
			List<String> fechas = BaseDatos.fechasDeJornada(j);

			int paquetes = 0;
			double importe = 0;
			for (Venta v : ventas) {
				paquetes += v.getCantidad();
				importe += v.getImportePagar();
			}

			String nombre = "Jornada " + j;
			if (BaseDatos.esJornadaActual(j)) {
				nombre += " (actual)";
			}
			String inicio = fechas.isEmpty() ? "-" : fechas.get(0);

			r.append(String.format("%-18s %-20s %7d %9d %12s%n",
					nombre, inicio, ventas.size(), paquetes,
					formatoDinero.format(importe)));

			totalVentas += ventas.size();
			totalPaquetes += paquetes;
			totalImporte += importe;
		}

		r.append("----------------------------------------------------------------\n");
		r.append(String.format("%-18s %-20s %7d %9d %12s%n",
				"TOTAL", "", totalVentas, totalPaquetes,
				formatoDinero.format(totalImporte)));
		r.append("\nSeleccione una jornada en la lista para ver su detalle.\n");
		return r.toString();
	}

	// ------------------------------------------------------------
	// Detalle de una jornada
	// ------------------------------------------------------------
	private String detalleJornada(int jornada) {
		List<Venta> ventas = BaseDatos.ventasDeJornada(jornada);
		List<String> fechas = BaseDatos.fechasDeJornada(jornada);

		StringBuilder r = new StringBuilder();
		r.append("JORNADA " + jornada);
		if (BaseDatos.esJornadaActual(jornada)) {
			r.append(" (en curso)");
		}
		r.append("\n----------------------------------------------------------------\n");

		if (ventas.isEmpty()) {
			r.append("Esta jornada todavía no tiene ventas.\n");
			return r.toString();
		}

		int paquetes = 0;
		double compras = 0;
		double descuentos = 0;
		double pagar = 0;
		int obsequios = 0;
		int premios = 0;
		Map<String, Integer> porModelo = new LinkedHashMap<String, Integer>();

		for (Venta v : ventas) {
			paquetes += v.getCantidad();
			compras += v.getImporteCompra();
			descuentos += v.getImporteDescuento();
			pagar += v.getImportePagar();
			if (v.getObsequio() != null && !v.getObsequio().isEmpty()) {
				obsequios++;
			}
			if (v.getPremioSorpresa() != null && !v.getPremioSorpresa().isEmpty()) {
				premios++;
			}
			porModelo.merge(v.getModelo(), v.getCantidad(), Integer::sum);
		}

		r.append("Primera venta: " + fechas.get(0) + "\n");
		r.append("Última venta: " + fechas.get(fechas.size() - 1) + "\n\n");

		r.append("Ventas realizadas: " + ventas.size() + "\n");
		r.append("Paquetes vendidos: " + paquetes + "\n");
		r.append("Importe de compras: S/ " + formatoDinero.format(compras) + "\n");
		r.append("Importe de descuentos: S/ " + formatoDinero.format(descuentos) + "\n");
		r.append("Total recaudado: S/ " + formatoDinero.format(pagar) + "\n");
		r.append("Obsequios entregados: " + obsequios + "\n");
		r.append("Premios sorpresa entregados: " + premios + "\n\n");

		r.append("PAQUETES POR MODELO\n");
		for (Map.Entry<String, Integer> m : porModelo.entrySet()) {
			r.append("  " + m.getKey() + ": " + m.getValue() + "\n");
		}

		r.append("\nDETALLE DE VENTAS\n");
		r.append(String.format("%-8s %-20s %-10s %5s %12s%n",
				"Cliente", "Fecha y hora", "Modelo", "Cant.", "A pagar (S/)"));
		for (int i = 0; i < ventas.size(); i++) {
			Venta v = ventas.get(i);
			String fecha = i < fechas.size() ? fechas.get(i) : "-";
			r.append(String.format("%-8d %-20s %-10s %5d %12s%n",
					v.getNumeroCliente(), fecha, v.getModelo(),
					v.getCantidad(), formatoDinero.format(v.getImportePagar())));
		}
		return r.toString();
	}
}
