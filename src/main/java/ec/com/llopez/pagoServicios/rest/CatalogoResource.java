package ec.com.llopez.pagoServicios.rest;


import java.util.List;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import ec.com.llopez.pagoServicios.dao.CatalogoDAO;
import ec.com.llopez.pagoServicios.model.Catalogo;

@Path("/catalogos")
@Produces(MediaType.APPLICATION_JSON)
public class CatalogoResource {
	
	private CatalogoDAO catalagoDao= new CatalogoDAO();
	
	@GET
	@Path("/{codigo}")
	public List<Catalogo> obtenerCatalogo(@PathParam("codigo") String cod){
		return catalagoDao.obtenerCatalogo(cod);		
	}

}
