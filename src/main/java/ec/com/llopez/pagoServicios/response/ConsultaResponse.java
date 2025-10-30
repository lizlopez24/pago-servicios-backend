package ec.com.llopez.pagoServicios.response;

public class ConsultaResponse {
	
	private int codigo;
	private String mensaje;
	private DataResponse data;
	
	
	public ConsultaResponse(int codigo, String mensaje, DataResponse data) {
		super();
		this.codigo = codigo;
		this.mensaje = mensaje;
		this.data = data;
	}
	
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public DataResponse getData() {
		return data;
	}
	public void setData(DataResponse data) {
		this.data = data;
	}
	
	

}
