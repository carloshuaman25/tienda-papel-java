package ventas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.DecimalFormat;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

/**
 * Panel que ocupa el centro de la ventana principal. Muestra el estado de
 * la jornada en curso y se actualiza solo cada vez que la ventana principal
 * vuelve a estar activa (por ejemplo, al cerrar la ventana de ventas).
 */
public class PanelInicio extends JPanel {

	private static final long serialVersionUID = 1L;

	private DecimalFormat formatoDinero = new DecimalFormat("0.00");
	private JFrame padre;

	private JLabel lblJornada;
	private JLabel lblVentas;
	private JLabel lblPaquetes;
	private JLabel lblTotal;
	private JLabel lblProximo;
	private JProgressBar barraOptima;
	private JLabel lblObsequio;
	private JLabel lblPremio;

	public PanelInicio(JFrame padre) {
		this.padre = padre;
		setLayout(new BorderLayout(0, 10));
		setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

		// ---- Encabezado
		JPanel encabezado = new JPanel(new GridLayout(2, 1));
		JLabel titulo = new JLabel("Tienda de papel higiénico", SwingConstants.CENTER);
		titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 22f));
		lblJornada = new JLabel("", SwingConstants.CENTER);
		lblJornada.setFont(lblJornada.getFont().deriveFont(Font.PLAIN, 14f));
		lblJornada.setForeground(Color.DARK_GRAY);
		encabezado.add(titulo);
		encabezado.add(lblJornada);
		add(encabezado, BorderLayout.NORTH);

		// ---- Centro: tarjetas, progreso y promociones
		JPanel centro = new JPanel();
		centro.setLayout(new BoxLayout(centro, BoxLayout.Y_AXIS));

		JPanel tarjetas = new JPanel(new GridLayout(1, 4, 10, 0));
		lblVentas = new JLabel();
		lblPaquetes = new JLabel();
		lblTotal = new JLabel();
		lblProximo = new JLabel();
		tarjetas.add(crearTarjeta("Ventas", lblVentas));
		tarjetas.add(crearTarjeta("Paquetes vendidos", lblPaquetes));
		tarjetas.add(crearTarjeta("Total recaudado", lblTotal));
		tarjetas.add(crearTarjeta("Próximo cliente", lblProximo));
		tarjetas.setAlignmentX(LEFT_ALIGNMENT);
		centro.add(tarjetas);
		centro.add(Box.createVerticalStrut(14));

		JLabel etiquetaOptima = new JLabel("Avance hacia la cantidad óptima");
		etiquetaOptima.setAlignmentX(LEFT_ALIGNMENT);
		centro.add(etiquetaOptima);
		centro.add(Box.createVerticalStrut(4));
		barraOptima = new JProgressBar(0, 1);
		barraOptima.setStringPainted(true);
		barraOptima.setAlignmentX(LEFT_ALIGNMENT);
		barraOptima.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 24));
		centro.add(barraOptima);
		centro.add(Box.createVerticalStrut(14));

		JPanel promociones = new JPanel(new GridLayout(2, 1, 0, 4));
		promociones.setBorder(BorderFactory.createTitledBorder("Promociones vigentes"));
		lblObsequio = new JLabel();
		lblPremio = new JLabel();
		promociones.add(lblObsequio);
		promociones.add(lblPremio);
		promociones.setAlignmentX(LEFT_ALIGNMENT);
		centro.add(promociones);

		add(centro, BorderLayout.CENTER);

		// ---- Botones de acceso rápido
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
		JButton btnVender = new JButton("Nueva venta");
		btnVender.setFont(btnVender.getFont().deriveFont(Font.BOLD, 14f));
		btnVender.addActionListener(e -> {
			VentanaDialogoVender dialogo = new VentanaDialogoVender();
			dialogo.setLocationRelativeTo(this.padre);
			dialogo.setVisible(true);
			actualizar();
		});
		JButton btnHistorial = new JButton("Historial de jornadas");
		btnHistorial.addActionListener(e -> {
			VentanaDialogoHistorial dialogo = new VentanaDialogoHistorial();
			dialogo.setLocationRelativeTo(this.padre);
			dialogo.setVisible(true);
			actualizar();
		});
		botones.add(btnVender);
		botones.add(btnHistorial);
		add(botones, BorderLayout.SOUTH);

		// Se actualiza cada vez que la ventana principal vuelve a estar activa
		padre.addWindowListener(new WindowAdapter() {
			@Override
			public void windowActivated(WindowEvent e) {
				actualizar();
			}
		});

		actualizar();
	}

	private JPanel crearTarjeta(String titulo, JLabel valor) {
		JPanel tarjeta = new JPanel(new GridLayout(2, 1));
		tarjeta.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(Color.LIGHT_GRAY),
				BorderFactory.createEmptyBorder(8, 6, 8, 6)));
		tarjeta.setBackground(Color.WHITE);

		JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
		lblTitulo.setForeground(Color.GRAY);
		valor.setHorizontalAlignment(SwingConstants.CENTER);
		valor.setFont(valor.getFont().deriveFont(Font.BOLD, 20f));

		tarjeta.add(lblTitulo);
		tarjeta.add(valor);
		return tarjeta;
	}

	// Vuelve a leer los datos de Parte_ventas y refresca la pantalla
	public void actualizar() {
		int paquetes = 0;
		double total = 0;
		for (Venta v : Parte_ventas.ventas) {
			paquetes += v.getCantidad();
			total += v.getImportePagar();
		}

		lblJornada.setText("Jornada " + BaseDatos.getJornadaActual() + " en curso");
		lblVentas.setText(String.valueOf(Parte_ventas.ventas.size()));
		lblPaquetes.setText(String.valueOf(paquetes));
		lblTotal.setText("S/ " + formatoDinero.format(total));
		lblProximo.setText("N° " + (Parte_ventas.cont + 1));

		// Cantidad óptima
		int optima = Math.max(Parte_ventas.cantidadOptimaPaquetes, 1);
		barraOptima.setMaximum(optima);
		barraOptima.setValue(Math.min(paquetes, optima));
		if (paquetes >= Parte_ventas.cantidadOptimaPaquetes) {
			barraOptima.setString("¡Cantidad óptima alcanzada! (" + paquetes + " de "
					+ Parte_ventas.cantidadOptimaPaquetes + " paquetes)");
		} else {
			barraOptima.setString(paquetes + " de " + Parte_ventas.cantidadOptimaPaquetes
					+ " paquetes");
		}

		// Promociones
		lblObsequio.setText("Obsequio: " + Parte_ventas.obsequio + " (compras de "
				+ Parte_ventas.cantidadMinimaPaquetes + " o más paquetes)");

		int numeroPremio = Parte_ventas.numeroClienteSorpresa;
		int proximo = Parte_ventas.cont + 1;
		String premio = Parte_ventas.premioSorpresa;
		if (proximo == numeroPremio) {
			lblPremio.setText("Premio sorpresa: ¡el próximo cliente gana " + premio + "!");
		} else if (proximo < numeroPremio) {
			int faltan = numeroPremio - proximo;
			lblPremio.setText("Premio sorpresa: " + premio + " para el cliente N° "
					+ numeroPremio + " (faltan " + faltan
					+ (faltan == 1 ? " venta)" : " ventas)"));
		} else {
			lblPremio.setText("Premio sorpresa: " + premio + " (el cliente N° "
					+ numeroPremio + " ya fue atendido en esta jornada)");
		}
	}
}
