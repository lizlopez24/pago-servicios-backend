package ec.com.llopez.pagoServicios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CuentaDAO {

	private static final String UPDATECUENTA = "update prueba.cuenta set saldo=? where id=?";
	
	public boolean updateSaldo(double saldoactual, int id) {
		try (Connection conneccion = DatabaseConnection.getConnection();
				PreparedStatement prepare = conneccion.prepareStatement(UPDATECUENTA);) {
			
			prepare.setDouble(1, saldoactual);
			prepare.setInt(2, id);
			
			int filas = prepare.executeUpdate();
			return filas>0 ? true : false;
			
		} catch (Exception e) {
			System.out.println(e);
			return false;
		}
	}
}
