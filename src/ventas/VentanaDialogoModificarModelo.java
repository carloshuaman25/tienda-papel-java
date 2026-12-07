package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaDialogoModificarModelo extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtSuavidad;
	private JTextField txtNumHoja;
	private JTextField txtTamHoja;
	private JTextField txtPrecio;
	private JButton btnCerrar;
	private JButton btnGrabar;
	private JComboBox cboModelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoModificarModelo dialog = new VentanaDialogoModificarModelo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoModificarModelo() {
		setTitle("Modificar modelo");
		setBounds(100, 100, 500, 230);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblModelo = new JLabel("Modelo");
			lblModelo.setBounds(25, 25, 46, 14);
			contentPanel.add(lblModelo);
		}
		{
			JLabel lblSuavidad = new JLabel("Suavidad");
			lblSuavidad.setBounds(25, 50, 65, 14);
			contentPanel.add(lblSuavidad);
		}
		{
			JLabel lblNumHoja = new JLabel("N\u00FAmero de hojas por rollo");
			lblNumHoja.setBounds(25, 75, 150, 14);
			contentPanel.add(lblNumHoja);
		}
		{
			JLabel lblTamHoja = new JLabel("Tama\u00F1o de hoja");
			lblTamHoja.setBounds(25, 100, 100, 14);
			contentPanel.add(lblTamHoja);
		}
		{
			JLabel lblPrecio = new JLabel("Precio (S/.)");
			lblPrecio.setBounds(25, 125, 65, 14);
			contentPanel.add(lblPrecio);
		}
		{
			cboModelo = new JComboBox();
			cboModelo.addActionListener(this);
			cboModelo.setModel(new DefaultComboBoxModel(new String[] {
				    Parte_ventas.modelo0, Parte_ventas.modelo1, Parte_ventas.modelo2,
				    Parte_ventas.modelo3, Parte_ventas.modelo4}));
			cboModelo.setBounds(185, 21, 125, 22);
			contentPanel.add(cboModelo);
		}
		{
			txtSuavidad = new JTextField();
			txtSuavidad.setText(Parte_ventas.suavidad0);
			txtSuavidad.setBounds(185, 47, 125, 20);
			contentPanel.add(txtSuavidad);
			txtSuavidad.setColumns(10);
		}
		{
			txtNumHoja = new JTextField();
			txtNumHoja.setText(Integer.toString(Parte_ventas.hojas0));
			txtNumHoja.setBounds(185, 72, 125, 20);
			contentPanel.add(txtNumHoja);
			txtNumHoja.setColumns(10);
		}
		{
			txtTamHoja = new JTextField();
			txtTamHoja.setText(Parte_ventas.tamaño0);
			txtTamHoja.setBounds(185, 97, 125, 20);
			contentPanel.add(txtTamHoja);
			txtTamHoja.setColumns(10);
		}
		{
			txtPrecio = new JTextField();
			txtPrecio.setText(String.valueOf(Parte_ventas.precio0));
			txtPrecio.setBounds(185, 122, 125, 20);
			contentPanel.add(txtPrecio);
			txtPrecio.setColumns(10);
		}
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.addActionListener(this);
		btnCerrar.setBounds(360, 21, 89, 23);
		contentPanel.add(btnCerrar);
		
		btnGrabar = new JButton("Grabar");
		btnGrabar.addActionListener(this);
		btnGrabar.setBounds(360, 46, 89, 23);
		contentPanel.add(btnGrabar);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnGrabar) {
			actionPerformedBtnGrabar(e);
		}
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnCerrar(e);
		}
		if (e.getSource() == cboModelo) {
			actionPerformedCboModelo(e);
		}
	}
	protected void actionPerformedCboModelo(ActionEvent e) {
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
		txtNumHoja.setText(Integer.toString(Cantidad));
		txtTamHoja.setText(Tamaño);
		txtPrecio.setText(String.valueOf(Precio));
	}
	protected void actionPerformedBtnCerrar(ActionEvent e) {
		dispose();
	}
	protected void actionPerformedBtnGrabar(ActionEvent e) {

		int Modelo = cboModelo.getSelectedIndex();

		String suavidad = txtSuavidad.getText().trim();
		String tamaño = txtTamHoja.getText().trim();

		// Validar campos de texto
		if (suavidad.isEmpty()) {
			JOptionPane.showMessageDialog(
				this,
				"Ingrese la suavidad del papel.",
				"Dato inválido",
				JOptionPane.WARNING_MESSAGE
			);
			txtSuavidad.requestFocus();
			return;
		}

		if (tamaño.isEmpty()) {
			JOptionPane.showMessageDialog(
				this,
				"Ingrese el tamaño de la hoja.",
				"Dato inválido",
				JOptionPane.WARNING_MESSAGE
			);
			txtTamHoja.requestFocus();
			return;
		}

		// Convertir y validar números
		int cantidadHojas;
		double precio;

		try {
			cantidadHojas = Integer.parseInt(txtNumHoja.getText().trim());
			precio = Double.parseDouble(txtPrecio.getText().trim());
		} catch (NumberFormatException ex) {

			JOptionPane.showMessageDialog(
				this,
				"El número de hojas debe ser un número entero y el precio debe ser un número válido.",
				"Datos inválidos",
				JOptionPane.ERROR_MESSAGE
			);

			return;
		}

		// Validar valores positivos
		if (cantidadHojas <= 0) {

			JOptionPane.showMessageDialog(
				this,
				"El número de hojas debe ser mayor que cero.",
				"Dato inválido",
				JOptionPane.WARNING_MESSAGE
			);

			txtNumHoja.requestFocus();
			return;
		}

		if (precio <= 0) {

			JOptionPane.showMessageDialog(
				this,
				"El precio debe ser mayor que cero.",
				"Dato inválido",
				JOptionPane.WARNING_MESSAGE
			);

			txtPrecio.requestFocus();
			return;
		}

		// Guardar los cambios
		if (Modelo == 0) {

			Parte_ventas.suavidad0 = suavidad;
			Parte_ventas.hojas0 = cantidadHojas;
			Parte_ventas.tamaño0 = tamaño;
			Parte_ventas.precio0 = precio;

		}
		else if (Modelo == 1) {

			Parte_ventas.suavidad1 = suavidad;
			Parte_ventas.hojas1 = cantidadHojas;
			Parte_ventas.tamaño1 = tamaño;
			Parte_ventas.precio1 = precio;

		}
		else if (Modelo == 2) {

			Parte_ventas.suavidad2 = suavidad;
			Parte_ventas.hojas2 = cantidadHojas;
			Parte_ventas.tamaño2 = tamaño;
			Parte_ventas.precio2 = precio;

		}
		else if (Modelo == 3) {

			Parte_ventas.suavidad3 = suavidad;
			Parte_ventas.hojas3 = cantidadHojas;
			Parte_ventas.tamaño3 = tamaño;
			Parte_ventas.precio3 = precio;

		}
		else if (Modelo == 4) {

			Parte_ventas.suavidad4 = suavidad;
			Parte_ventas.hojas4 = cantidadHojas;
			Parte_ventas.tamaño4 = tamaño;
			Parte_ventas.precio4 = precio;
		}
		BaseDatos.guardarModelos();

		JOptionPane.showMessageDialog(
			this,
			"Los datos del modelo fueron modificados correctamente.",
			"Modificación realizada",
			JOptionPane.INFORMATION_MESSAGE
		);
	}
}
