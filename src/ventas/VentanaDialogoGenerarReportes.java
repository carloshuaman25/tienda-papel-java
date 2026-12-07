package ventas;

import java.awt.BorderLayout;

import java.text.DecimalFormat;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;

public class VentanaDialogoGenerarReportes extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JComboBox cboTipoReporte;
	private JTextArea txtSalida;
	private JButton btnCerrar;
	
	private DecimalFormat formatoDinero = new DecimalFormat("0.00");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoGenerarReportes dialog = new VentanaDialogoGenerarReportes();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void generarReporte() {
	    
	    int opcion = cboTipoReporte.getSelectedIndex();

	    switch (opcion) {
	        case 0:
	            reporteModelos();
	            break;
	        case 1:
	            reporteDescuentos();
	            break;
	        case 2:
	            reporteObsequio();
	            break;
	        case 3:
	            reportePremioSorpresa();
	            break;
	        case 4:
	            reporteConfiguracionGeneral();
	            break;
	        case 5:
	        	reporteVentas();
	        	break;
	    }
	}
	
	private void reporteModelos() {

	    String reporte = "";

	    reporte += "========================================\n";
	    reporte += "           REPORTE DE MODELOS\n";
	    reporte += "========================================\n\n";

	    reporte += "Modelo: " + Parte_ventas.modelo0 + "\n";
	    reporte += "Suavidad: " + Parte_ventas.suavidad0 + "\n";
	    reporte += "Hojas: " + Parte_ventas.hojas0 + "\n";
	    reporte += "Tamaño: " + Parte_ventas.tamaño0 + "\n";
	    reporte += "Precio: S/ " + formatoDinero.format(Parte_ventas.precio0) + "\n\n";

	    reporte += "----------------------------------------\n\n";

	    reporte += "Modelo: " + Parte_ventas.modelo1 + "\n";
	    reporte += "Suavidad: " + Parte_ventas.suavidad1 + "\n";
	    reporte += "Hojas: " + Parte_ventas.hojas1 + "\n";
	    reporte += "Tamaño: " + Parte_ventas.tamaño1 + "\n";
	    reporte += "Precio: S/ " + formatoDinero.format(Parte_ventas.precio1) + "\n\n";

	    reporte += "----------------------------------------\n\n";

	    reporte += "Modelo: " + Parte_ventas.modelo2 + "\n";
	    reporte += "Suavidad: " + Parte_ventas.suavidad2 + "\n";
	    reporte += "Hojas: " + Parte_ventas.hojas2 + "\n";
	    reporte += "Tamaño: " + Parte_ventas.tamaño2 + "\n";
	    reporte += "Precio: S/ " + formatoDinero.format(Parte_ventas.precio2) + "\n\n";

	    reporte += "----------------------------------------\n\n";

	    reporte += "Modelo: " + Parte_ventas.modelo3 + "\n";
	    reporte += "Suavidad: " + Parte_ventas.suavidad3 + "\n";
	    reporte += "Hojas: " + Parte_ventas.hojas3 + "\n";
	    reporte += "Tamaño: " + Parte_ventas.tamaño3 + "\n";
	    reporte += "Precio: S/ " + formatoDinero.format(Parte_ventas.precio3) + "\n\n";

	    reporte += "----------------------------------------\n\n";

	    reporte += "Modelo: " + Parte_ventas.modelo4 + "\n";
	    reporte += "Suavidad: " + Parte_ventas.suavidad4 + "\n";
	    reporte += "Hojas: " + Parte_ventas.hojas4 + "\n";
	    reporte += "Tamaño: " + Parte_ventas.tamaño4 + "\n";
	    reporte += "Precio: S/ " + formatoDinero.format(Parte_ventas.precio4) + "\n";

	    txtSalida.setText(reporte);
	}
	
	private void reporteDescuentos() {

	    String reporte = "";

	    reporte += "========================================\n";
	    reporte += "        REPORTE DE DESCUENTOS\n";
	    reporte += "========================================\n\n";

	    reporte += "1 a 5 unidades       : " + Parte_ventas.porcentaje1 + "%\n";
	    reporte += "6 a 10 unidades      : " + Parte_ventas.porcentaje2 + "%\n";
	    reporte += "11 a 15 unidades     : " + Parte_ventas.porcentaje3 + "%\n";
	    reporte += "Más de 15 unidades   : " + Parte_ventas.porcentaje4 + "%\n";

	    txtSalida.setText(reporte);
	}
	
	private void reporteObsequio() {

	    String reporte = "";

	    reporte += "========================================\n";
	    reporte += "           REPORTE DE OBSEQUIO\n";
	    reporte += "========================================\n\n";

	    reporte += "Cantidad mínima de paquetes: "
	            + Parte_ventas.cantidadMinimaPaquetes + "\n";

	    reporte += "Obsequio: "
	            + Parte_ventas.obsequio + "\n";

	    txtSalida.setText(reporte);
	}
	
	private void reportePremioSorpresa() {

	    String reporte = "";

	    reporte += "========================================\n";
	    reporte += "       REPORTE DE PREMIO SORPRESA\n";
	    reporte += "========================================\n\n";

	    reporte += "Número de cliente sorpresa: "
	            + Parte_ventas.numeroClienteSorpresa + "\n";

	    reporte += "Premio sorpresa: "
	            + Parte_ventas.premioSorpresa + "\n";

	    txtSalida.setText(reporte);
	}
	
	private void reporteConfiguracionGeneral() {

	    String reporte = "";

	    reporte += "========================================\n";
	    reporte += "       REPORTE DE CONFIGURACIÓN\n";
	    reporte += "========================================\n\n";

	    reporte += "CANTIDAD ÓPTIMA\n";
	    reporte += "Cantidad óptima de paquetes: "
	            + Parte_ventas.cantidadOptimaPaquetes + "\n\n";

	    reporte += "OBSEQUIO\n";
	    reporte += "Cantidad mínima: "
	            + Parte_ventas.cantidadMinimaPaquetes + " paquetes\n";
	    reporte += "Obsequio: "
	            + Parte_ventas.obsequio + "\n\n";

	    reporte += "PREMIO SORPRESA\n";
	    reporte += "Número de cliente: "
	            + Parte_ventas.numeroClienteSorpresa + "\n";
	    reporte += "Premio: "
	            + Parte_ventas.premioSorpresa + "\n\n";

	    reporte += "DESCUENTOS\n";
	    reporte += "1 a 5 unidades: "
	            + Parte_ventas.porcentaje1 + "%\n";
	    reporte += "6 a 10 unidades: "
	            + Parte_ventas.porcentaje2 + "%\n";
	    reporte += "11 a 15 unidades: "
	            + Parte_ventas.porcentaje3 + "%\n";
	    reporte += "Más de 15 unidades: "
	            + Parte_ventas.porcentaje4 + "%\n";

	    txtSalida.setText(reporte);
	}
	
	private void reporteVentas() {

		String reporte = "";

		int totalVentas = Parte_ventas.ventas.size();
		int totalPaquetes = 0;

		double totalCompras = 0;
		double totalDescuentos = 0;
		double totalPagar = 0;
		
		double mayorVenta = 0;
		int clienteMayorVenta = 0;
		double promedioVenta = 0;
		double promedioPaquetes = 0;

		String modeloMasVendido = "";
		int mayorCantidad = 0;

		int cantidadConfort = 0;
		int cantidadSecreto = 0;
		int cantidadCarmin = 0;
		int cantidadPetalo = 0;
		int cantidadPanda = 0;
		
		int totalObsequios = 0;
		int totalPremiosSorpresa = 0;

		for (Venta venta : Parte_ventas.ventas) {

			totalPaquetes += venta.getCantidad();
			totalCompras += venta.getImporteCompra();
			totalDescuentos += venta.getImporteDescuento();
			totalPagar += venta.getImportePagar();
			
			if (venta.getImportePagar() > mayorVenta) {
			    mayorVenta = venta.getImportePagar();
			    clienteMayorVenta = venta.getNumeroCliente();
			}
			
			if (!venta.getObsequio().isEmpty()) {
				totalObsequios++;
			}

			if (!venta.getPremioSorpresa().isEmpty()) {
				totalPremiosSorpresa++;
			}

			if (venta.getModelo().equals(Parte_ventas.modelo0)) {
				cantidadConfort += venta.getCantidad();
			}

			if (venta.getModelo().equals(Parte_ventas.modelo1)) {
				cantidadSecreto += venta.getCantidad();
			}

			if (venta.getModelo().equals(Parte_ventas.modelo2)) {
				cantidadCarmin += venta.getCantidad();
			}

			if (venta.getModelo().equals(Parte_ventas.modelo3)) {
				cantidadPetalo += venta.getCantidad();
			}

			if (venta.getModelo().equals(Parte_ventas.modelo4)) {
				cantidadPanda += venta.getCantidad();
			}
		}
		
		if (totalVentas > 0) {
		    promedioVenta = totalPagar / totalVentas;
		    promedioPaquetes = (double) totalPaquetes / totalVentas;
		}

		if (cantidadConfort > mayorCantidad) {
			mayorCantidad = cantidadConfort;
			modeloMasVendido = Parte_ventas.modelo0;
		}

		if (cantidadSecreto > mayorCantidad) {
			mayorCantidad = cantidadSecreto;
			modeloMasVendido = Parte_ventas.modelo1;
		}

		if (cantidadCarmin > mayorCantidad) {
			mayorCantidad = cantidadCarmin;
			modeloMasVendido = Parte_ventas.modelo2;
		}

		if (cantidadPetalo > mayorCantidad) {
			mayorCantidad = cantidadPetalo;
			modeloMasVendido = Parte_ventas.modelo3;
		}

		if (cantidadPanda > mayorCantidad) {
			mayorCantidad = cantidadPanda;
			modeloMasVendido = Parte_ventas.modelo4;
		}

		reporte += "========================================\n";
		reporte += "             REPORTE DE VENTAS\n";
		reporte += "========================================\n\n";

		reporte += "RESUMEN GENERAL\n";
		reporte += "----------------------------------------\n";
		reporte += "Total de ventas realizadas: "
				+ totalVentas + "\n";

		reporte += "Total de paquetes vendidos: "
				+ totalPaquetes + "\n";

		reporte += "Total de compras: S/ "
				+ formatoDinero.format(totalCompras) + "\n";
		
		reporte += "Total de descuentos: S/ "
				+ formatoDinero.format(totalDescuentos) + "\n";
		
		reporte += "Total recaudado: S/ "
				+ formatoDinero.format(totalPagar) + "\n\n";
		
		reporte += "ESTADÍSTICAS DE VENTAS\n";
		reporte += "----------------------------------------\n";

		if (totalVentas > 0) {
		    reporte += "Promedio por venta: S/ "
		            + formatoDinero.format(promedioVenta) + "\n";

		    reporte += "Promedio de paquetes por venta: "
		            + formatoDinero.format(promedioPaquetes) + "\n";

		    reporte += "Venta de mayor importe: S/ "
		            + formatoDinero.format(mayorVenta) + "\n";

		    reporte += "Cliente de la mayor venta: "
		            + clienteMayorVenta + "\n";
		} else {
		    reporte += "No existen ventas para calcular estadísticas.\n";
		}

		reporte += "\n";

		reporte += "VENTAS POR MODELO\n";
		reporte += "----------------------------------------\n";

		reporte += Parte_ventas.modelo0 + ": "
				+ cantidadConfort + " paquetes\n";

		reporte += Parte_ventas.modelo1 + ": "
				+ cantidadSecreto + " paquetes\n";

		reporte += Parte_ventas.modelo2 + ": "
				+ cantidadCarmin + " paquetes\n";

		reporte += Parte_ventas.modelo3 + ": "
				+ cantidadPetalo + " paquetes\n";

		reporte += Parte_ventas.modelo4 + ": "
				+ cantidadPanda + " paquetes\n";

		reporte += "\n";

		reporte += "MODELO CON MAYOR CANTIDAD VENDIDA\n";
		reporte += "----------------------------------------\n";

		if (totalVentas > 0) {
			reporte += "Modelo: " + modeloMasVendido + "\n";
			reporte += "Cantidad: " + mayorCantidad + " paquetes\n";
		} else {
			reporte += "No existen ventas registradas.\n";
		}

		reporte += "\n";

		reporte += "CANTIDAD ÓPTIMA DE VENTAS\n";
		reporte += "----------------------------------------\n";
		reporte += "Cantidad óptima configurada: "
				+ Parte_ventas.cantidadOptimaPaquetes + " paquetes\n";
		reporte += "Paquetes vendidos: "
				+ totalPaquetes + "\n";
		if (totalPaquetes >= Parte_ventas.cantidadOptimaPaquetes) {
			reporte += "Estado: cantidad óptima alcanzada (excedente de "
					+ (totalPaquetes - Parte_ventas.cantidadOptimaPaquetes) + " paquetes)\n";
		} else {
			reporte += "Estado: faltan "
					+ (Parte_ventas.cantidadOptimaPaquetes - totalPaquetes)
					+ " paquetes para alcanzar la cantidad óptima\n";
		}
		reporte += "\n";
		reporte += "PROMOCIONES Y PREMIOS\n";
		reporte += "----------------------------------------\n";

		reporte += "Ventas con obsequio: "
				+ totalObsequios + "\n";

		reporte += "Premios sorpresa entregados: "
				+ totalPremiosSorpresa + "\n\n";
		
		reporte += "DETALLE DE VENTAS\n";
		reporte += "========================================\n";

		for (Venta venta : Parte_ventas.ventas) {

			reporte += "\nCliente: "
					+ venta.getNumeroCliente() + "\n";

			reporte += "Modelo: "
					+ venta.getModelo() + "\n";

			reporte += "Cantidad: "
					+ venta.getCantidad() + " paquetes\n";

			reporte += "Precio unitario: S/ "
					+ formatoDinero.format(venta.getPrecioUnitario()) + "\n";
			
			reporte += "Importe de compra: S/ "
					+ formatoDinero.format(venta.getImporteCompra()) + "\n";
			
			reporte += "Descuento: S/ "
					+ formatoDinero.format(venta.getImporteDescuento()) + "\n";
			
			reporte += "Importe pagado: S/ "
					+ formatoDinero.format(venta.getImportePagar()) + "\n";
			
			reporte += "Efectivo recibido: S/ "
					+ formatoDinero.format(venta.getEfectivo()) + "\n";
			
			reporte += "Vuelto: S/ "
					+ formatoDinero.format(venta.getVuelto()) + "\n";

			if (!venta.getObsequio().isEmpty()) {
				reporte += "Obsequio: "
						+ venta.getObsequio() + "\n";
			}

			if (!venta.getPremioSorpresa().isEmpty()) {
				reporte += "Premio sorpresa: "
						+ venta.getPremioSorpresa() + "\n";
			}

			reporte += "----------------------------------------\n";
		}

		txtSalida.setText(reporte);
	}
	
	/**
	 * Create the dialog.
	 */
	public VentanaDialogoGenerarReportes() {
		setTitle("Generar reportes");
		setBounds(100, 100, 635, 335);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblTipoReporte = new JLabel("Tipo de reporte");
			lblTipoReporte.setBounds(20, 15, 95, 14);
			contentPanel.add(lblTipoReporte);
		}
		{
			cboTipoReporte = new JComboBox();
			cboTipoReporte.setBounds(125, 11, 335, 22);
			cboTipoReporte.addItem("Reporte de modelos");
			cboTipoReporte.addItem("Reporte de descuentos");
			cboTipoReporte.addItem("Reporte de obsequio");
			cboTipoReporte.addItem("Reporte de premio sorpresa");
			cboTipoReporte.addItem("Reporte de configuración general");
			cboTipoReporte.addItem("Reporte de ventas");
			contentPanel.add(cboTipoReporte);
			cboTipoReporte.addActionListener(e -> generarReporte());
		}
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.setBounds(505, 11, 89, 23);
			contentPanel.add(btnCerrar);
			btnCerrar.addActionListener(e -> dispose());
		}
		{
			JScrollPane scpScroll = new JScrollPane();
			scpScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
			scpScroll.setBounds(20, 47, 574, 238);
			contentPanel.add(scpScroll);
			{
				txtSalida = new JTextArea();
				txtSalida.setEditable(false);
				scpScroll.setViewportView(txtSalida);
			}
		}
		generarReporte();
	}

}
