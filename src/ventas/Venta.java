package ventas;

public class Venta {

	private int numeroCliente;
	private String modelo;
	private int cantidad;
	private double precioUnitario;
	private double importeCompra;
	private double importeDescuento;
	private double importePagar;
	private double efectivo;
	private double vuelto;
	private String obsequio;
	private String premioSorpresa;

	public Venta(int numeroCliente, String modelo, int cantidad,
			double precioUnitario, double importeCompra,
			double importeDescuento, double importePagar,
			double efectivo, double vuelto, String obsequio,
			String premioSorpresa) {

		this.numeroCliente = numeroCliente;
		this.modelo = modelo;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.importeCompra = importeCompra;
		this.importeDescuento = importeDescuento;
		this.importePagar = importePagar;
		this.efectivo = efectivo;
		this.vuelto = vuelto;
		this.obsequio = obsequio;
		this.premioSorpresa = premioSorpresa;
	}

	public int getNumeroCliente() {
		return numeroCliente;
	}

	public String getModelo() {
		return modelo;
	}

	public int getCantidad() {
		return cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public double getImporteCompra() {
		return importeCompra;
	}

	public double getImporteDescuento() {
		return importeDescuento;
	}

	public double getImportePagar() {
		return importePagar;
	}

	public double getEfectivo() {
		return efectivo;
	}

	public double getVuelto() {
		return vuelto;
	}

	public String getObsequio() {
		return obsequio;
	}

	public String getPremioSorpresa() {
		return premioSorpresa;
	}
}