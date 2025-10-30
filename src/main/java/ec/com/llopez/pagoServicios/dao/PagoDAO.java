package ec.com.llopez.pagoServicios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ec.com.llopez.pagoServicios.model.Pago;

public class PagoDAO {
	private static final String INSERT_SQL="INSERT INTO prueba.pago (valor, fecha, fvencimiento,contrato, descripcion, idcuenta)\r\n"
			+ "        VALUES (?, ?, ?, ?, ?, ?) RETURNING idpago";
	
	public int  registrarPago(Pago pago) {
        try (Connection conneccion= DatabaseConnection.getConnection();
             PreparedStatement ps = conneccion.prepareStatement(INSERT_SQL)) {

        	ps.setDouble(1, pago.getValor());
        	ps.setString(2, pago.getFecha());
        	ps.setString(3, pago.getFvencimiento());
        	ps.setString(4, pago.getContrato());
        	ps.setString(5, pago.getDescripcion());
        	ps.setInt(6, pago.getIdcuenta());

        	 try (ResultSet rs = ps.executeQuery()) { 
                 if (rs.next()) return rs.getInt(1);
             }
             return -1;
             
        } catch (Exception e) {
            System.err.println("Error al registrar el pago: " + e);
            e.printStackTrace();
            return -1;
        }
    }
}
