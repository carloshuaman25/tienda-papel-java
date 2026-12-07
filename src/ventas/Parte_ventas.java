package ventas;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Parte_ventas extends JFrame implements ActionListener {
	
	// Datos mínimos del primer modelo
	public static String modelo0 = "Confort";
	public static String suavidad0 = "Poco suave";
	public static int hojas0 = 300;
	public static String tamaño0 = "10 cm x 10 cm";
	public static double precio0 = 2.0;
	// Datos mínimos del segundo modelo
	public static String modelo1 = "Secreto";
	public static String suavidad1 = "Suave";
	public static int hojas1 = 500;
	public static String tamaño1 = "10.2 cm x 10.2 cm";
	public static double precio1 = 2.8;
	// Datos mínimos del tercer modelo
	public static String modelo2 = "Carmin";
	public static String suavidad2 = "Muy suave";
	public static int hojas2 = 600;
	public static String tamaño2 = "10.5 cm x 11.0 cm";
	public static double precio2 = 3.2;
	// Datos mínimos del cuarto modelo
	public static String modelo3 = "Pétalo";
	public static String suavidad3 = "Super suave";
	public static int hojas3 = 600;
	public static String tamaño3 = "10.5 cm x 11.0 cm";
	public static double precio3 = 4.0;
	// Datos mínimos del quinto modelo
	public static String modelo4 = "Panda";
	public static String suavidad4 = "Super suave";
	public static int hojas4 = 500;
	public static String tamaño4 = "11.0 cm x 11.0 cm";
	public static double precio4 = 3.6;
	// Porcentajes de descuento
	public static double porcentaje1 = 10.0;
	public static double porcentaje2 = 15.0;
	public static double porcentaje3 = 20.0;
	public static double porcentaje4 = 25.0;


	// Cantidad óptima de paquetes vendidos
	public static int cantidadOptimaPaquetes = 20;
	// Cantidad mínima de paquetes adquiridos para obtener el obsequio
	public static int cantidadMinimaPaquetes = 5;
	// Obsequio
	public static String obsequio = "Paquete de pañuelos";
	// Número de cliente que recibe el premio sorpresa
	public static int numeroClienteSorpresa = 8;
	// Premio sorpresa
	public static String premioSorpresa = "Caja de chocolate";
	
	// Contador compradores
	public static int cont = 0;
	
	// Ventas Históricas
	public static ArrayList<Venta> ventas = new ArrayList<Venta>();

	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnArchivo;
	private JMenu mnMantenimiento;
	private JMenu mnVentas;
	private JMenu mnConfiguracion;
	private JMenu mnAyuda;
	private JMenuItem mntmSalir;
	private JMenuItem mntmConsuModel;
	private JMenuItem mntmModifModel;
	private JMenuItem mntmListarModel;
	private JMenuItem mntmVender;
	private JMenuItem mntmGenerarRepor;
	private JMenuItem mntmNuevaJornada;
	private JMenuItem mntmHistorial;
	private JMenuItem mntmConfDesc;
	private JMenuItem mntmConfObse;
	private JMenuItem mntmConfCantOp;
	private JMenuItem mntmConfPremio;
	private JMenuItem mntmAcercaTi;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				BaseDatos.iniciar();
				try {
					Parte_ventas frame = new Parte_ventas();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Parte_ventas() {
		setTitle("Tienda 1.0");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 670, 420);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		mnArchivo = new JMenu("Archivo");
		menuBar.add(mnArchivo);
		
		mntmSalir = new JMenuItem("Salir");
		mntmSalir.addActionListener(this);
		mnArchivo.add(mntmSalir);
		
		mnMantenimiento = new JMenu("Mantenimiento");
		menuBar.add(mnMantenimiento);
		
		mntmConsuModel = new JMenuItem("Consultar modelo");
		mntmConsuModel.addActionListener(this);
		mnMantenimiento.add(mntmConsuModel);
		
		mntmModifModel = new JMenuItem("Modificar modelo");
		mntmModifModel.addActionListener(this);
		mnMantenimiento.add(mntmModifModel);
		
		mntmListarModel = new JMenuItem("Listar modelo");
		mntmListarModel.addActionListener(this);
		mnMantenimiento.add(mntmListarModel);
		
		mnVentas = new JMenu("Ventas");
		menuBar.add(mnVentas);
		
		mntmVender = new JMenuItem("Vender");
		mntmVender.addActionListener(this);
		mnVentas.add(mntmVender);
		
		mntmGenerarRepor = new JMenuItem("Generar reportes");
		mntmGenerarRepor.addActionListener(this);
		mnVentas.add(mntmGenerarRepor);
		
		mntmNuevaJornada = new JMenuItem("Nueva jornada");
		mntmNuevaJornada.addActionListener(this);
		mnVentas.add(mntmNuevaJornada);
		
		mntmHistorial = new JMenuItem("Historial de jornadas");
		mntmHistorial.addActionListener(this);
		mnVentas.add(mntmHistorial);
		
		mnConfiguracion = new JMenu("Configuraci\u00F3n");
		menuBar.add(mnConfiguracion);
		
		mntmConfDesc = new JMenuItem("Configurar descuentos");
		mntmConfDesc.addActionListener(this);
		mnConfiguracion.add(mntmConfDesc);
		
		mntmConfObse = new JMenuItem("Configurar obsequio");
		mntmConfObse.addActionListener(this);
		mnConfiguracion.add(mntmConfObse);
		
		mntmConfCantOp = new JMenuItem("Configurar cantidad \u00F3ptima de paquetes vendidos");
		mntmConfCantOp.addActionListener(this);
		mnConfiguracion.add(mntmConfCantOp);
		
		mntmConfPremio = new JMenuItem("Configurar premio sorpresa");
		mntmConfPremio.addActionListener(this);
		mnConfiguracion.add(mntmConfPremio);
		
		mnAyuda = new JMenu("Ayuda");
		menuBar.add(mnAyuda);
		
		mntmAcercaTi = new JMenuItem("Acerca de Tienda");
		mntmAcercaTi.addActionListener(this);
		mnAyuda.add(mntmAcercaTi);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		PanelInicio panelInicio = new PanelInicio(this);
		contentPane.add(panelInicio, BorderLayout.CENTER);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == mntmHistorial) {
		    VentanaDialogoHistorial vdh = new VentanaDialogoHistorial();
		    vdh.setLocationRelativeTo(this);
		    vdh.setVisible(true);
		}
		else if (e.getSource() == mntmNuevaJornada) {
	        BaseDatos.nuevaJornada(this);
	    }
		else if (e.getSource() == mntmAcercaTi) {
			actionPerformedMntmNewMenuItem_10(e);
		}
		else if (e.getSource() == mntmConfPremio) {
			actionPerformedMntmNewMenuItem_9(e);
		}
		else if (e.getSource() == mntmConfCantOp) {
			actionPerformedMntmNewMenuItem_8(e);
		}
		else if (e.getSource() == mntmConfObse) {
			actionPerformedMntmNewMenuItem_7(e);
		}
		else if (e.getSource() == mntmConfDesc) {
			actionPerformedMntmNewMenuItem_6(e);
		}
		else if (e.getSource() == mntmGenerarRepor) {
			actionPerformedMntmNewMenuItem_5(e);
		}
		else if (e.getSource() == mntmVender) {
			actionPerformedMntmNewMenuItem_4(e);
		}
		else if (e.getSource() == mntmListarModel) {
			actionPerformedMntmNewMenuItem_3(e);
		}
		else if (e.getSource() == mntmModifModel) {
			actionPerformedMntmNewMenuItem_2(e);
		}
		else if (e.getSource() == mntmConsuModel) {
			actionPerformedMntmNewMenuItem_1(e);
		}
		else if (e.getSource() == mntmSalir) {
			actionPerformedMntmNewMenuItem(e);
		}
	}
	protected void actionPerformedMntmNewMenuItem(ActionEvent e) {
		System.exit(0);
	}
	protected void actionPerformedMntmNewMenuItem_1(ActionEvent e) {
		VentanaDialogoConsultarModelo vdcm = new VentanaDialogoConsultarModelo();
		vdcm.setLocationRelativeTo(this);
		vdcm.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_2(ActionEvent e) {
		VentanaDialogoModificarModelo vdmm = new VentanaDialogoModificarModelo();
		vdmm.setLocationRelativeTo(this);
		vdmm.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_3(ActionEvent e) {
		VentanaDialogoListarModelo vdlm = new VentanaDialogoListarModelo();
		vdlm.setLocationRelativeTo(this);
		vdlm.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_4(ActionEvent e) {
		VentanaDialogoVender vdv = new VentanaDialogoVender();
		vdv.setLocationRelativeTo(this);
		vdv.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_5(ActionEvent e) {
		VentanaDialogoGenerarReportes vdgr = new VentanaDialogoGenerarReportes();
		vdgr.setLocationRelativeTo(this);
		vdgr.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_6(ActionEvent e) {
		VentanaDialogoConfigurarDescuentos vdcd = new VentanaDialogoConfigurarDescuentos();
		vdcd.setLocationRelativeTo(this);
		vdcd.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_7(ActionEvent e) {
		VentanaDialogoConfigurarObsequio vdco = new VentanaDialogoConfigurarObsequio();
		vdco.setLocationRelativeTo(this);
		vdco.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_8(ActionEvent e) {
		VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos vdccopv = new VentanaDialogoConfigurarCantidadOptimaPaquetesVendidos();
		vdccopv.setLocationRelativeTo(this);
		vdccopv.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_9(ActionEvent e) {
		VentanaDialogoPremioSorpresa vdps = new VentanaDialogoPremioSorpresa();
		vdps.setLocationRelativeTo(this);
		vdps.setVisible(true);
	}
	protected void actionPerformedMntmNewMenuItem_10(ActionEvent e) {
		VentanaDialogoAcercaTienda vdat = new VentanaDialogoAcercaTienda();
		vdat.setLocationRelativeTo(this);
		vdat.setVisible(true);
	}
}
