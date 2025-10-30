package ec.com.llopez.pagoServicios.rest;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import ec.com.llopez.pagoServicios.client.ClienteEntidad;
import ec.com.llopez.pagoServicios.dao.ClienteDAO;
import ec.com.llopez.pagoServicios.dto.ClienteCuentaDTO;
import ec.com.llopez.pagoServicios.response.ConsultaResponse;

@Path("/consulta")
@Produces(MediaType.APPLICATION_JSON)
public class ConsultaResource {
	
	private ClienteEntidad cliente= new ClienteEntidad();
	private ClienteDAO informacionCliente= new ClienteDAO();
	
	@GET
	@Path("/{contrato}")
	public ConsultaResponse obtenerValorPagar(@PathParam("contrato") String cont){
		return cliente.consultarInformacion(cont);
	}
	
	@GET
	@Path("/login/{identificacion}")
	public ClienteCuentaDTO obtenerInformacionCliente(@PathParam("identificacion") String cedula){
		return informacionCliente.obtenerInformacionCliente(cedula);
	}
}
