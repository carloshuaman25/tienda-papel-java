package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCantidadOptima;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos dialog = new VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Save that
	 */
	private void guardarCantidadOptima() {
	    try {
	        int cantidadOptima = Integer.parseInt(txtCantidadOptima.getText().trim());

	        if (cantidadOptima <= 0) {
	            JOptionPane.showMessageDialog(
	                this,
	                "La cantidad óptima debe ser mayor que cero.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	        Parte_ventas.cantidadOptimaPaquetes = cantidadOptima;
	        
	        BaseDatos.guardarConfiguracion();

	        JOptionPane.showMessageDialog(
	            this,
	            "La cantidad óptima fue configurada correctamente.",
	            "Configuración guardada",
	            JOptionPane.INFORMATION_MESSAGE
	        );

	        dispose();

	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(
	            this,
	            "Ingrese un número entero válido.",
	            "Dato inválido",
	            JOptionPane.ERROR_MESSAGE
	        );
	    }
	}
	
	/**
	 * Create the dialog.
	 */
	public VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos() {
		setTitle("Configurar cantidad \u00F3ptima de paquetes vendidos");
		setBounds(100, 100, 535, 175);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblCantidadOptima = new JLabel("Cantidad \u00F3ptima de paquetes vendidos");
			lblCantidadOptima.setBounds(10, 30, 205, 14);
			contentPanel.add(lblCantidadOptima);
		}
		{
			txtCantidadOptima = new JTextField();
			txtCantidadOptima.setBounds(215, 27, 86, 20);
			contentPanel.add(txtCantidadOptima);
			txtCantidadOptima.setColumns(10);
			txtCantidadOptima.setText(String.valueOf(Parte_ventas.cantidadOptimaPaquetes));
		}
		{
			JButton btnAceptar = new JButton("Aceptar");
			btnAceptar.setBounds(395, 26, 89, 23);
			contentPanel.add(btnAceptar);
			btnAceptar.addActionListener(e -> guardarCantidadOptima());
		}
		{
			JButton btnCancelar = new JButton("Cancelar");
			btnCancelar.setBounds(395, 55, 89, 23);
			contentPanel.add(btnCancelar);
			btnCancelar.addActionListener(e -> dispose());
		}
	}

}
