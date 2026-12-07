package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JScrollBar;
import javax.swing.JSpinner;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaDialogoListarModelo extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JScrollPane scpListado;
	private JTextArea txtListado;
	private JButton btnListar;
	private JButton btnCerrar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoListarModelo dialog = new VentanaDialogoListarModelo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoListarModelo() {
		setTitle("Listar modelo");
		setBounds(100, 100, 510, 290);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			btnCerrar = new JButton("Cerrar");
			btnCerrar.addActionListener(this);
			btnCerrar.setBounds(150, 214, 89, 23);
			contentPanel.add(btnCerrar);
		}
		{
			btnListar = new JButton("Listar");
			btnListar.addActionListener(this);
			btnListar.setBounds(250, 213, 89, 23);
			contentPanel.add(btnListar);
		}
		
		scpListado = new JScrollPane();
		scpListado.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scpListado.setBounds(25, 21, 441, 182);
		contentPanel.add(scpListado);
		
		txtListado = new JTextArea();
		txtListado.setEditable(false);
		scpListado.setViewportView(txtListado);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCerrar) {
			actionPerformedBtnNewButton(e);
		}
		if (e.getSource() == btnListar) {
			actionPerformedBtnNewButton_1(e);
		}
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {

		txtListado.setText("");

		txtListado.append("========================================\n");
		txtListado.append("           LISTADO DE MODELOS\n");
		txtListado.append("========================================\n\n");

		txtListado.append("Modelo : " + Parte_ventas.modelo0 + "\n");
		txtListado.append("Suavidad : " + Parte_ventas.suavidad0 + "\n");
		txtListado.append("Hojas : " + Parte_ventas.hojas0 + "\n");
		txtListado.append("Tamaño : " + Parte_ventas.tamaño0 + "\n");
		txtListado.append("Precio : S/ " + String.format("%.2f", Parte_ventas.precio0) + "\n");
		txtListado.append("----------------------------------------\n\n");

		txtListado.append("Modelo : " + Parte_ventas.modelo1 + "\n");
		txtListado.append("Suavidad : " + Parte_ventas.suavidad1 + "\n");
		txtListado.append("Hojas : " + Parte_ventas.hojas1 + "\n");
		txtListado.append("Tamaño : " + Parte_ventas.tamaño1 + "\n");
		txtListado.append("Precio : S/ " + String.format("%.2f", Parte_ventas.precio1) + "\n");
		txtListado.append("----------------------------------------\n\n");

		txtListado.append("Modelo : " + Parte_ventas.modelo2 + "\n");
		txtListado.append("Suavidad : " + Parte_ventas.suavidad2 + "\n");
		txtListado.append("Hojas : " + Parte_ventas.hojas2 + "\n");
		txtListado.append("Tamaño : " + Parte_ventas.tamaño2 + "\n");
		txtListado.append("Precio : S/ " + String.format("%.2f", Parte_ventas.precio2) + "\n");
		txtListado.append("----------------------------------------\n\n");

		txtListado.append("Modelo : " + Parte_ventas.modelo3 + "\n");
		txtListado.append("Suavidad : " + Parte_ventas.suavidad3 + "\n");
		txtListado.append("Hojas : " + Parte_ventas.hojas3 + "\n");
		txtListado.append("Tamaño : " + Parte_ventas.tamaño3 + "\n");
		txtListado.append("Precio : S/ " + String.format("%.2f", Parte_ventas.precio3) + "\n");
		txtListado.append("----------------------------------------\n\n");

		txtListado.append("Modelo : " + Parte_ventas.modelo4 + "\n");
		txtListado.append("Suavidad : " + Parte_ventas.suavidad4 + "\n");
		txtListado.append("Hojas : " + Parte_ventas.hojas4 + "\n");
		txtListado.append("Tamaño : " + Parte_ventas.tamaño4 + "\n");
		txtListado.append("Precio : S/ " + String.format("%.2f", Parte_ventas.precio4) + "\n");
		txtListado.append("----------------------------------------\n");
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		dispose();
	}
}
