package ec.com.llopez.pagoServicios.model;

public class Cliente {
	
	private int idcliente;
	private String identificacion;
	private String nombre;
	
	public Cliente() {}
	
	public Cliente(int idcliente, String identificacion, String nombre) {
		super();
		this.idcliente = idcliente;
		this.identificacion = identificacion;
		this.nombre = nombre;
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

	public void setIdentificacion(String cedula) {
		this.identificacion = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	

}
