package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

import java.text.DecimalFormat;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaDialogoVender extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblModelPapel;
	private JLabel lblCantPaque;
	private JLabel lblEfectivo;
	private JComboBox cboModelPapel;
	private JTextField txtCantPaque;
	private JTextField txtEfectivo;
	private JButton btnVender;
	private JButton btnCerrar;
	private JScrollPane scpScroll;
	private JTextArea txtSalida;
	private DecimalFormat formatoDinero = new DecimalFormat("0.00");

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoVender dialog = new VentanaDialogoVender();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoVender() {
		setTitle("Vender papel higi\u00E9nico");
		setBounds(100, 100, 620, 355);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblModelPapel = new JLabel("Modelo de papel");
		lblModelPapel.setBounds(25, 25, 95, 14);
		contentPanel.add(lblModelPapel);
		
		lblCantPaque = new JLabel("Cantidad de paquetes");
		lblCantPaque.setBounds(25, 50, 130, 14);
		contentPanel.add(lblCantPaque);
		
		lblEfectivo = new JLabel("Efectivo");
		lblEfectivo.setBounds(25, 75, 55, 14);
		contentPanel.add(lblEfectivo);
		
		cboModelPapel = new JComboBox();
		cboModelPapel.setModel(new DefaultComboBoxModel(new String[] {
			    Parte_ventas.modelo0, Parte_ventas.modelo1, Parte_ventas.modelo2,
			    Parte_ventas.modelo3, Parte_ventas.modelo4}));
		cboModelPapel.setBounds(185, 21, 120, 22);
		contentPanel.add(cboModelPapel);
		
		txtCantPaque = new JTextField();
		txtCantPaque.setBounds(185, 47, 120, 20);
		contentPanel.add(txtCantPaque);
		txtCantPaque.setColumns(10);
		
		txtEfectivo = new JTextField();
		txtEfectivo.setBounds(185, 72, 120, 20);
		contentPanel.add(txtEfectivo);
		txtEfectivo.setColumns(10);
		
		btnVender = new JButton("Vender");
		btnVender.addActionListener(this);
		btnVender.setBounds(470, 21, 89, 23);
		contentPanel.add(btnVender);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(470, 46, 89, 23);
		contentPanel.add(btnCerrar);
		
		scpScroll = new JScrollPane();
		scpScroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scpScroll.setBounds(25, 115, 549, 190);
		contentPanel.add(scpScroll);
		
		txtSalida = new JTextArea();
		txtSalida.setEditable(false);
		scpScroll.setViewportView(txtSalida);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == btnVender) {
			actionPerformedBtnVender(e);
		}
	}
	protected void actionPerformedBtnVender(ActionEvent e) {
		String ModeloPapel = "";
		Double PrecioPapel=0.0;
		
		int modelo;
		modelo = cboModelPapel.getSelectedIndex();
		
		Double efectivo;
		int cantidad;
		
	/**
	 * Validations and others...
	 */

		try {
		    efectivo = Double.parseDouble(txtEfectivo.getText());
		    cantidad = Integer.parseInt(txtCantPaque.getText());
		} catch (NumberFormatException ex) {
		    javax.swing.JOptionPane.showMessageDialog(
		        this,
		        "Ingrese valores numéricos válidos.",
		        "Datos incorrectos",
		        javax.swing.JOptionPane.ERROR_MESSAGE
		    );
		    return;
		}
		
		if (cantidad <= 0) {
		    javax.swing.JOptionPane.showMessageDialog(
		        this,
		        "La cantidad de paquetes debe ser mayor que cero.",
		        "Cantidad inválida",
		        javax.swing.JOptionPane.WARNING_MESSAGE
		    );
		    return;
		}
		
		if (efectivo < 0) {
		    javax.swing.JOptionPane.showMessageDialog(
		        this,
		        "El efectivo no puede ser negativo.",
		        "Efectivo inválido",
		        javax.swing.JOptionPane.WARNING_MESSAGE
		    );
		    return;
		}
		
		if (Double.isNaN(efectivo) || Double.isInfinite(efectivo)) {
		    javax.swing.JOptionPane.showMessageDialog(
		        this,
		        "Ingrese un monto de efectivo válido.",
		        "Efectivo inválido",
		        javax.swing.JOptionPane.WARNING_MESSAGE
		    );
		    return;
		}
		
		if (modelo == 0) {
		    ModeloPapel = Parte_ventas.modelo0;
		    PrecioPapel = Parte_ventas.precio0;
		}
		else if (modelo == 1) {
		    ModeloPapel = Parte_ventas.modelo1;
		    PrecioPapel = Parte_ventas.precio1;
		}
		else if (modelo == 2) {
		    ModeloPapel = Parte_ventas.modelo2;
		    PrecioPapel = Parte_ventas.precio2;
		}
		else if (modelo == 3) {
		    ModeloPapel = Parte_ventas.modelo3;
		    PrecioPapel = Parte_ventas.precio3;
		}
		else if (modelo == 4) {
		    ModeloPapel = Parte_ventas.modelo4;
		    PrecioPapel = Parte_ventas.precio4;
		}
		
		Double impCompra, impDescuento=0.0;
		
		impCompra = PrecioPapel*cantidad;
		if(cantidad>=1 && cantidad<=5)
			impDescuento = impCompra * (Parte_ventas.porcentaje1)/100;
		if(cantidad>=6 && cantidad <=10)
			impDescuento = impCompra * (Parte_ventas.porcentaje2)/100;
		if(cantidad>=11 && cantidad<=15)
			impDescuento = impCompra * (Parte_ventas.porcentaje3)/100;
		if(cantidad>15)
			impDescuento = impCompra * (Parte_ventas.porcentaje4)/100;
		
		Double impPagar;
		
		impPagar = impCompra - impDescuento;
		
		String obsequio = "";
		
		if(cantidad>=Parte_ventas.cantidadMinimaPaquetes)
			obsequio = Parte_ventas.obsequio;
		
		if (efectivo < impPagar) {
		    javax.swing.JOptionPane.showMessageDialog(
		        this,
		        "El efectivo ingresado es insuficiente.\n" +
		        "Monto a pagar: S/ " + formatoDinero.format(impPagar) +
		        "\nEfectivo recibido: S/ " + formatoDinero.format(efectivo),
		        "Efectivo insuficiente",
		        javax.swing.JOptionPane.WARNING_MESSAGE
		    );
		    return;
		}

		Parte_ventas.cont++;
		
		String premioSor = "";

		if (Parte_ventas.cont == Parte_ventas.numeroClienteSorpresa) {
		    premioSor = Parte_ventas.premioSorpresa;
		}
		
		Double vuelto;
		vuelto = efectivo - impPagar;
		
		Venta nuevaVenta = new Venta(
				Parte_ventas.cont,
				ModeloPapel,
				cantidad,
				PrecioPapel,
				impCompra,
				impDescuento,
				impPagar,
				efectivo,
				vuelto,
				obsequio,
				premioSor
		);

		Parte_ventas.ventas.add(nuevaVenta);
		
		BaseDatos.guardarVenta(nuevaVenta);
		BaseDatos.guardarConfiguracion();
		
		txtSalida.setText("");
		txtSalida.append("Número de cliente: " +Parte_ventas.cont + "\n");
		txtSalida.append("El modelo del papel es: "+ModeloPapel+"\n");
		txtSalida.append("El precio por cada paquete es: S/ " + formatoDinero.format(PrecioPapel) + "\n");
		txtSalida.append("La cantidad de paquetes vendidos es: " + cantidad + "\n");
		txtSalida.append("El importe de compra es: S/ " + formatoDinero.format(impCompra) + "\n");
		txtSalida.append("El importe de descuento es: S/ " + formatoDinero.format(impDescuento) + "\n");
		txtSalida.append("El importe a pagar es: S/ " + formatoDinero.format(impPagar) + "\n");
		if(cantidad>=Parte_ventas.cantidadMinimaPaquetes)
			txtSalida.append("El obsequio es: "+obsequio+"\n");
		if(Parte_ventas.cont==Parte_ventas.numeroClienteSorpresa)
			txtSalida.append("El premio sorpresa es: "+premioSor+"\n");
		txtSalida.append("El vuelto es: S/ " + formatoDinero.format(vuelto) + "\n");
		
		txtCantPaque.setText("");
		txtEfectivo.setText("");
		txtCantPaque.requestFocus();
		
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
}
