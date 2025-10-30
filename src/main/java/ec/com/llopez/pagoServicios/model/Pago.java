package ec.com.llopez.pagoServicios.model;

public class Pago {
	private int idpago;
	private double valor;
	private String fecha;
	private String fvencimiento;
	private String descripcion;
	private String contrato;
	private int idcuenta;
	
	public Pago() {}	
	
	public Pago(double valor, String fecha, String fvencimiento, String descripcion, String contrato,
			int idcuenta) {
		super();
		this.valor = valor;
		this.fecha = fecha;
		this.fvencimiento = fvencimiento;
		this.descripcion = descripcion;
		this.contrato = contrato;
		this.idcuenta = idcuenta;
	}

	public int getIdpago() {
		return idpago;
	}

	public void setIdpago(int idpago) {
		this.idpago = idpago;
	}

	public double getValor() {
		return valor;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	public String getFvencimiento() {
		return fvencimiento;
	}

	public void setFvencimiento(String fvencimiento) {
		this.fvencimiento = fvencimiento;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public int getIdcuenta() {
		return idcuenta;
	}
	public void setIdcuenta(int idcuenta) {
		this.idcuenta = idcuenta;
	}
	
	
	

}
