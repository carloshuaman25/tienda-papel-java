package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;

public class VentanaDialogoConsultarModelo extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblModelo;
	private JLabel lblSuavidad;
	private JLabel lblNumeroHojas;
	private JLabel lblTamanoHoja;
	private JLabel lblPrecio;
	private JTextField txtSuavidad;
	private JTextField txtnumhojas;
	private JTextField txtTamaño;
	private JTextField txtPrecio;
	private JButton btnCerrar;
	private JComboBox cboModelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoConsultarModelo dialog = new VentanaDialogoConsultarModelo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoConsultarModelo() {
		setTitle("Consultar modelo");
		setResizable(false);
		setBounds(100, 100, 500, 230);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblModelo = new JLabel("Modelo");
		lblModelo.setBounds(25, 25, 46, 14);
		contentPanel.add(lblModelo);
		
		lblSuavidad = new JLabel("Suavidad");
		lblSuavidad.setBounds(25, 50, 65, 14);
		contentPanel.add(lblSuavidad);
		
		lblNumeroHojas = new JLabel("Numero de hojas por rollo");
		lblNumeroHojas.setBounds(25, 75, 150, 14);
		contentPanel.add(lblNumeroHojas);
		
		lblTamanoHoja = new JLabel("Tama\u00F1o de hoja");
		lblTamanoHoja.setBounds(25, 100, 100, 14);
		contentPanel.add(lblTamanoHoja);
		
		lblPrecio = new JLabel("Precio (S/.)");
		lblPrecio.setBounds(25, 125, 65, 14);
		contentPanel.add(lblPrecio);
		
		txtSuavidad = new JTextField();
		txtSuavidad.setText(Parte_ventas.suavidad0);
		txtSuavidad.setEditable(false);
		txtSuavidad.setBounds(185, 47, 125, 20);
		contentPanel.add(txtSuavidad);
		txtSuavidad.setColumns(10);
		
		txtnumhojas = new JTextField();
		txtnumhojas.setText(Integer.toString(Parte_ventas.hojas0));
		txtnumhojas.setEditable(false);
		txtnumhojas.setBounds(185, 72, 125, 20);
		contentPanel.add(txtnumhojas);
		txtnumhojas.setColumns(10);
		
		txtTamaño = new JTextField();
		txtTamaño.setText(Parte_ventas.tamaño0);
		txtTamaño.setEditable(false);
		txtTamaño.setBounds(185, 97, 125, 20);
		contentPanel.add(txtTamaño);
		txtTamaño.setColumns(10);
		
		txtPrecio = new JTextField();
		txtPrecio.setText(String.valueOf(Parte_ventas.precio0));
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(185, 122, 125, 20);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(360, 21, 89, 23);
		contentPanel.add(btnCerrar);
		
		cboModelo = new JComboBox();
		cboModelo.setModel(new DefaultComboBoxModel(new String[] {
			    Parte_ventas.modelo0, Parte_ventas.modelo1, Parte_ventas.modelo2,
			    Parte_ventas.modelo3, Parte_ventas.modelo4}));
		cboModelo.addActionListener(this);
		cboModelo.setBounds(185, 21, 125, 22);
		contentPanel.add(cboModelo);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnNewButton(e);
		}
		if (e.getSource() == cboModelo) {
			actionPerformedComboBox(e);
		}
	}
	protected void actionPerformedComboBox(ActionEvent e) {
		int Modelo;
		String Suavidad = "";
		String Tamaño = "";
		int Cantidad = 0;
		double Precio = 0;
		Modelo = cboModelo.getSelectedIndex();
		if(Modelo == 0) {
			Suavidad = Parte_ventas.suavidad0;
			Cantidad = Parte_ventas.hojas0;
			Tamaño = Parte_ventas.tamaño0;
			Precio = Parte_ventas.precio0;
		}
		else if(Modelo == 1) {
			Suavidad = Parte_ventas.suavidad1;
			Cantidad = Parte_ventas.hojas1;
			Tamaño = Parte_ventas.tamaño1;
			Precio = Parte_ventas.precio1;
		}
		else if(Modelo == 2) {
			Suavidad = Parte_ventas.suavidad2;
			Cantidad = Parte_ventas.hojas2;
			Tamaño = Parte_ventas.tamaño2;
			Precio = Parte_ventas.precio2;
		}
		else if(Modelo == 3) {
			Suavidad = Parte_ventas.suavidad3;
			Cantidad = Parte_ventas.hojas3;
			Tamaño = Parte_ventas.tamaño3;
			Precio = Parte_ventas.precio3;
		}
		else if(Modelo == 4) {
			Suavidad = Parte_ventas.suavidad4;
			Cantidad = Parte_ventas.hojas4;
			Tamaño = Parte_ventas.tamaño4;
			Precio = Parte_ventas.precio4;
		}
		txtSuavidad.setText(Suavidad);
		txtnumhojas.setText(Integer.toString(Cantidad));
		txtTamaño.setText(Tamaño);
		txtPrecio.setText(String.valueOf(Precio));
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
	dispose();
	}
}
