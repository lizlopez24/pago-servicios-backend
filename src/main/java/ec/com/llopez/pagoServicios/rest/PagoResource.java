package ec.com.llopez.pagoServicios.rest;

import java.net.URI;
import java.sql.SQLException;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import ec.com.llopez.pagoServicios.dao.CuentaDAO;
import ec.com.llopez.pagoServicios.dao.PagoDAO;
import ec.com.llopez.pagoServicios.dto.PagoRequest;
import ec.com.llopez.pagoServicios.dto.PagoResponse;
import ec.com.llopez.pagoServicios.model.Pago;

@Path("/pago")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PagoResource {

	@POST
	@Path("/registrar")
    public Response registrarPago(PagoRequest req, @Context UriInfo uriInfo) {
		
		//Inicia proceso de validación de informacion
        if (req == null) return Response.status(Response.Status.BAD_REQUEST).entity(PagoResponse.error("Body requerido")).build();
        if (isBlank(req.contrato))
            return Response.status(Response.Status.BAD_REQUEST).entity(PagoResponse.error("numeroContrato es obligatorio")).build();
        if (req.valorPagar == null || req.valorPagar <= 0)
            return Response.status(Response.Status.BAD_REQUEST).entity(PagoResponse.error("valorPagar debe ser > 0")).build();
        if (isBlank(req.fechaVencimiento) || isBlank(req.fechaPago))
            return Response.status(Response.Status.BAD_REQUEST).entity(PagoResponse.error("fechas requeridas")).build();

        //Crea el objeto para la inserción
        Pago pago = new Pago();
        pago.setContrato(req.contrato);
        pago.setDescripcion(req.descripcion);
        pago.setValor(req.valorPagar);
        pago.setFvencimiento(req.fechaVencimiento);
        pago.setFecha(req.fechaPago);
        pago.setIdcuenta(req.idcuenta);

        int idGen;
        try {
            idGen = new PagoDAO().registrarPago(pago);
        } catch (Exception e) {
            e.printStackTrace();
            return Response.serverError().entity(PagoResponse.error("Error al registrar pago")).build();
        }
        if (idGen <= 0) return Response.serverError().entity(PagoResponse.error("No se generó ID")).build();
        
        //Calcula, actualiza el saldo en la cuenta y responde.
        Double saldoActual = calcularSaldo(req.saldo, req.valorPagar, req.idcuenta);

        URI location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(idGen)).build();
        return Response.created(location).entity(PagoResponse.ok(idGen, saldoActual)).build();
    }
	
	
    private Double calcularSaldo(double saldo, double valor, int idcuenta) {
    	double saldoactual=saldo-valor;
    	boolean actualiza=new CuentaDAO().updateSaldo(saldoactual, idcuenta);    	
    	return actualiza ? saldoactual: saldo;
    }
	
	private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
