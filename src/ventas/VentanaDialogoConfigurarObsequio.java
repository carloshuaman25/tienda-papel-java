package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class VentanaDialogoConfigurarObsequio extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtCantidadMinima;
	private JTextField txtObsequio;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoConfigurarObsequio dialog = new VentanaDialogoConfigurarObsequio();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Save the "obsequio" settings
	 */
	private void guardarObsequio() {
	    try {
	        int cantidadMinima = Integer.parseInt(txtCantidadMinima.getText().trim());
	        String obsequioNuevo = txtObsequio.getText().trim();

	        if (cantidadMinima <= 0) {
	            JOptionPane.showMessageDialog(
	                this,
	                "La cantidad mínima debe ser mayor que cero.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	        if (obsequioNuevo.isEmpty()) {
	            JOptionPane.showMessageDialog(
	                this,
	                "Ingrese el nombre del obsequio.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	        Parte_ventas.cantidadMinimaPaquetes = cantidadMinima;
	        Parte_ventas.obsequio = obsequioNuevo;
	        
	        BaseDatos.guardarConfiguracion();

	        JOptionPane.showMessageDialog(
	            this,
	            "El obsequio fue configurado correctamente.",
	            "Configuración guardada",
	            JOptionPane.INFORMATION_MESSAGE
	        );

	        dispose();

	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(
	            this,
	            "La cantidad mínima debe ser un número entero válido.",
	            "Dato inválido",
	            JOptionPane.ERROR_MESSAGE
	        );
	    }
	}
	
	/**
	 * Create the dialog.
	 */
	public VentanaDialogoConfigurarObsequio() {
		setTitle("Configurar obsequio");
		setBounds(100, 100, 565, 160);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblCantidadMinima = new JLabel("Cantidad m\u00EDnima de paquetes adquiridos");
			lblCantidadMinima.setBounds(28, 28, 210, 14);
			contentPanel.add(lblCantidadMinima);
		}
		{
			JLabel lblObsequio = new JLabel("Obsequio");
			lblObsequio.setBounds(28, 53, 46, 14);
			contentPanel.add(lblObsequio);
		}
		{
			txtCantidadMinima = new JTextField();
			txtCantidadMinima.setBounds(248, 25, 86, 20);
			contentPanel.add(txtCantidadMinima);
			txtCantidadMinima.setColumns(10);
		}
		{
			txtObsequio = new JTextField();
			txtObsequio.setBounds(248, 50, 170, 20);
			contentPanel.add(txtObsequio);
			txtObsequio.setColumns(10);
			txtCantidadMinima.setText(String.valueOf(Parte_ventas.cantidadMinimaPaquetes));
			txtObsequio.setText(Parte_ventas.obsequio);
		}
		{
			JButton btnAceptar = new JButton("Aceptar");
			btnAceptar.setBounds(439, 24, 89, 23);
			contentPanel.add(btnAceptar);
			btnAceptar.addActionListener(e -> guardarObsequio());
		}
		{
			JButton btnCancelar = new JButton("Cancelar");
			btnCancelar.setBounds(439, 49, 89, 23);
			contentPanel.add(btnCancelar);
			btnCancelar.addActionListener(e -> dispose());
		}
	}

}
