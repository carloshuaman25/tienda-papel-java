package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;

public class VentanaDialogoAcercaTienda extends JDialog {

	private final JPanel contentPanel = new JPanel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoAcercaTienda dialog = new VentanaDialogoAcercaTienda();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoAcercaTienda() {
		setTitle("Acerca de la tienda");
		setBounds(100, 100, 500, 330);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblTitulo = new JLabel("TIENDA 1.0");
			lblTitulo.setBounds(185, 20, 150, 25);
			contentPanel.add(lblTitulo);
		}
		{
			JLabel lblDescripcion = new JLabel("Sistema de gestión de ventas");
			lblDescripcion.setBounds(150, 50, 220, 20);
			contentPanel.add(lblDescripcion);
		}
		JTextArea txtInformacion = new JTextArea();
		txtInformacion.setEditable(false);
		txtInformacion.setLineWrap(true);
		txtInformacion.setWrapStyleWord(true);
		txtInformacion.setText(
				"Este sistema permite gestionar los modelos de productos, "
				+ "realizar ventas y configurar los parámetros de la tienda.\n\n"
				+ "Versión: 1.0\n"
				+ "Tecnología: Java Swing\n"
				+ "Tipo de aplicación: Aplicación de escritorio\n\n"
				+ "Funciones principales:\n"
				+ "• Consultar y modificar modelos.\n"
				+ "• Registrar ventas.\n"
				+ "• Configurar descuentos.\n"
				+ "• Configurar obsequios.\n"
				+ "• Configurar premio sorpresa.\n"
				+ "• Generar reportes."
		);
		{
			JScrollPane scpInformacion = new JScrollPane(txtInformacion);
			scpInformacion.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
			scpInformacion.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			scpInformacion.setBounds(35, 80, 415, 150);
			contentPanel.add(scpInformacion);
		}
		{
			JButton btnCerrar = new JButton("Cerrar");
			btnCerrar.setBounds(195, 245, 100, 25);
			contentPanel.add(btnCerrar);
			btnCerrar.addActionListener(e -> dispose());
		}
	}
}