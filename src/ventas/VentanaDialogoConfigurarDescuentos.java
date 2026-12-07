package ventas;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class VentanaDialogoConfigurarDescuentos extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblUnid1;
	private JLabel lblUnid2;
	private JLabel lblUnid3;
	private JLabel lblUnid4;
	private JTextField txtUnid1;
	private JTextField txtUnid2;
	private JTextField txtUnid3;
	private JTextField txtUnid4;
	private JButton btnAceptar;
	private JButton btnCancelar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			VentanaDialogoConfigurarDescuentos dialog = new VentanaDialogoConfigurarDescuentos();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Create the method "guardarDescuentos".
	 */
	private void guardarDescuentos() {
	    try {
	    	double descuento1 = Double.parseDouble(txtUnid1.getText().trim());
	    	double descuento2 = Double.parseDouble(txtUnid2.getText().trim());
	    	double descuento3 = Double.parseDouble(txtUnid3.getText().trim());
	    	double descuento4 = Double.parseDouble(txtUnid4.getText().trim());
	    	
	    	if (Double.isNaN(descuento1) || Double.isInfinite(descuento1) ||
	    		Double.isNaN(descuento2) || Double.isInfinite(descuento2) ||
	    		Double.isNaN(descuento3) || Double.isInfinite(descuento3) ||
	    		Double.isNaN(descuento4) || Double.isInfinite(descuento4)) {

	    		JOptionPane.showMessageDialog(
	    			this,
	    		    "Ingrese porcentajes de descuento válidos.",
	    		    "Dato inválido",
	    		    JOptionPane.WARNING_MESSAGE
	    		);

	    		return;
	    	}

	        if (descuento1 < 0 || descuento1 > 100 ||
	            descuento2 < 0 || descuento2 > 100 ||
	            descuento3 < 0 || descuento3 > 100 ||
	            descuento4 < 0 || descuento4 > 100) {

	            JOptionPane.showMessageDialog(
	                this,
	                "Los descuentos deben estar entre 0 y 100.",
	                "Dato inválido",
	                JOptionPane.WARNING_MESSAGE
	            );

	            return;
	        }

	        Parte_ventas.porcentaje1 = descuento1;
	        Parte_ventas.porcentaje2 = descuento2;
	        Parte_ventas.porcentaje3 = descuento3;
	        Parte_ventas.porcentaje4 = descuento4;
	        
	        BaseDatos.guardarConfiguracion();

	        JOptionPane.showMessageDialog(
	            this,
	            "Los porcentajes de descuento fueron actualizados correctamente.",
	            "Configuración guardada",
	            JOptionPane.INFORMATION_MESSAGE
	        );

	        dispose();

	    } catch (NumberFormatException e) {

	        JOptionPane.showMessageDialog(
	            this,
	            "Ingrese únicamente valores numéricos.",
	            "Dato inválido",
	            JOptionPane.ERROR_MESSAGE
	        );
	    }
	}

	/**
	 * Create the dialog.
	 */
	public VentanaDialogoConfigurarDescuentos() {
		setTitle("Configurar porcentajes de descuentos");
		setBounds(100, 100, 450, 250);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblUnid1 = new JLabel("1 a 5 unidades");
		lblUnid1.setBounds(22, 22, 95, 14);
		contentPanel.add(lblUnid1);
		
		lblUnid2 = new JLabel("6 a 10 unidades");
		lblUnid2.setBounds(22, 47, 95, 14);
		contentPanel.add(lblUnid2);
		
		lblUnid3 = new JLabel("11 a 15 unidades");
		lblUnid3.setBounds(22, 72, 95, 14);
		contentPanel.add(lblUnid3);
		
		lblUnid4 = new JLabel("M\u00E1s de 15 unidades");
		lblUnid4.setBounds(22, 97, 110, 14);
		contentPanel.add(lblUnid4);
		
		txtUnid1 = new JTextField();
		txtUnid1.setBounds(140, 19, 86, 20);
		contentPanel.add(txtUnid1);
		txtUnid1.setColumns(10);
		
		txtUnid2 = new JTextField();
		txtUnid2.setBounds(140, 44, 86, 20);
		contentPanel.add(txtUnid2);
		txtUnid2.setColumns(10);
		
		txtUnid3 = new JTextField();
		txtUnid3.setBounds(140, 69, 86, 20);
		contentPanel.add(txtUnid3);
		txtUnid3.setColumns(10);
		
		txtUnid4 = new JTextField();
		txtUnid4.setBounds(140, 94, 86, 20);
		contentPanel.add(txtUnid4);
		txtUnid4.setColumns(10);
		
		txtUnid1.setText(String.valueOf(Parte_ventas.porcentaje1));
		txtUnid2.setText(String.valueOf(Parte_ventas.porcentaje2));
		txtUnid3.setText(String.valueOf(Parte_ventas.porcentaje3));
		txtUnid4.setText(String.valueOf(Parte_ventas.porcentaje4));
		
		btnAceptar = new JButton("Aceptar");
		btnAceptar.setBounds(324, 18, 89, 23);
		contentPanel.add(btnAceptar);
		btnAceptar.addActionListener(e -> guardarDescuentos());
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(324, 43, 89, 23);
		contentPanel.add(btnCancelar);
		btnCancelar.addActionListener(e -> dispose());
	}
}
