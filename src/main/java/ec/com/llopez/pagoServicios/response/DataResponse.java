package ec.com.llopez.pagoServicios.response;

public class DataResponse {
	
	private String numeroContrato;
	private String descripcion;
	private double valorPagar;
	private String fechaVencimiento;
	
	public DataResponse(String numeroContrato, String descripcion, double valorPagar, String fechaVencimiento) {
		super();
		this.numeroContrato = numeroContrato;
		this.descripcion = descripcion;
		this.valorPagar = valorPagar;
		this.fechaVencimiento = fechaVencimiento;
	}
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public double getValorPagar() {
		return valorPagar;
	}
	public void setValorPagar(double valorPagar) {
		this.valorPagar = valorPagar;
	}
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
	
}
