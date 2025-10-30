package ec.com.llopez.pagoServicios.dto;

public class ClienteCuentaDTO {
	private int idcliente;
	private String identificacion;
	private String nombre;
	private int idcuenta;
	private int numero;
	private double saldo;
	
	public ClienteCuentaDTO() {}
	
	public ClienteCuentaDTO(int idcliente, String identificacion, String nombre, int idcuenta, int numero,
			double saldo) {
		super();
		this.idcliente = idcliente;
		this.identificacion = identificacion;
		this.nombre = nombre;
		this.idcuenta = idcuenta;
		this.numero = numero;
		this.saldo = saldo;
	}



	public int getIdcuenta() {
		return idcuenta;
	}

	public void setIdcuenta(int idcuenta) {
		this.idcuenta = idcuenta;
	}

	public int getIdcliente() {
		return idcliente;
	}
	public void setIdcliente(int idcliente) {
		this.idcliente = idcliente;
	}
	public String getIdentificacion() {
		return identificacion;
	}
	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	

}
