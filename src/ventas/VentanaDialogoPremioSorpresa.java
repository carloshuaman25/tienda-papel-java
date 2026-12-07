package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class VentanaDialogoPremioSorpresa extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtNumClien;
	private JTextField txtPremSorp;
	private JButton btnAceptar;
	private JButton btnCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoPremioSorpresa dialog = new VentanaDialogoPremioSorpresa();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create configuration.
	 */
	private void configurarPremioSorpresa() {
	    try {
	        int numeroCliente = Integer.parseInt(txtNumClien.getText().trim());
	        String premio = txtPremSorp.getText().trim();

	        if (numeroCliente <= 0) {
	            JOptionPane.showMessageDialog(
	                this,
	                "El número de cliente debe ser mayor que cero.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	        if (premio.isEmpty()) {
	            JOptionPane.showMessageDialog(
	                this,
	                "Ingrese el premio sorpresa.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );
	            return;
	        }

	        Parte_ventas.numeroClienteSorpresa = numeroCliente;
	        Parte_ventas.premioSorpresa = premio;
	        
	        BaseDatos.guardarConfiguracion();

	        JOptionPane.showMessageDialog(
	            this,
	            "El premio sorpresa fue configurado correctamente.",
	            "Configuración guardada",
	            JOptionPane.INFORMATION_MESSAGE
	        );

	        dispose();

	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(
	            this,
	            "El número de cliente debe ser un número entero válido.",
	            "Dato inválido",
	            JOptionPane.ERROR_MESSAGE
	        );
	    }
	}
	
	/**
	 * Create the dialog.
	 */
	public VentanaDialogoPremioSorpresa() {
		setTitle("Configurar premio sorpresa");
		setBounds(100, 100, 450, 170);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNumClien = new JLabel("N\u00FAmero de cliente");
			lblNumClien.setBounds(21, 21, 95, 14);
			contentPanel.add(lblNumClien);
		}
		{
			JLabel lblPremSorp = new JLabel("Premio sorpresa");
			lblPremSorp.setBounds(21, 46, 95, 14);
			contentPanel.add(lblPremSorp);
		}
		{
			txtNumClien = new JTextField();
			txtNumClien.setBounds(130, 18, 170, 20);
			contentPanel.add(txtNumClien);
			txtNumClien.setColumns(10);
		}
		{
			txtPremSorp = new JTextField();
			txtPremSorp.setBounds(130, 43, 170, 20);
			contentPanel.add(txtPremSorp);
			txtPremSorp.setColumns(10);
			txtNumClien.setText(String.valueOf(Parte_ventas.numeroClienteSorpresa));
			txtPremSorp.setText(Parte_ventas.premioSorpresa);
		}
		{
		    btnAceptar = new JButton("Aceptar");
		    btnAceptar.setBounds(316, 17, 89, 23);
		    contentPanel.add(btnAceptar);

		    btnAceptar.addActionListener(e -> configurarPremioSorpresa());
		}
		{
		    btnCancelar = new JButton("Cancelar");
		    btnCancelar.setBounds(316, 42, 89, 23);
		    contentPanel.add(btnCancelar);

		    btnCancelar.addActionListener(e -> dispose());
		}
	}

}
