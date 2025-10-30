package ec.com.llopez.pagoServicios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ec.com.llopez.pagoServicios.dto.ClienteCuentaDTO;

public class ClienteDAO {

	private static final String SELECTCUENTA = "select cl.idcliente, identificacion, nombre, id, numero, saldo from prueba.cliente cl left join prueba.cuenta cu on cu.idcliente=cl.idcliente \r\n"
			+ "	where cl.identificacion=?";

	public ClienteCuentaDTO obtenerInformacionCliente(String cedula) {

		ClienteCuentaDTO usuario = new ClienteCuentaDTO();

		try (Connection conneccion = DatabaseConnection.getConnection();
				PreparedStatement prepare = conneccion.prepareStatement(SELECTCUENTA);) {
			prepare.setString(1, cedula);

			try (ResultSet result = prepare.executeQuery()) {
				while (result.next()) {
					usuario = new ClienteCuentaDTO(result.getInt("idcliente"), result.getString("identificacion"),
							result.getString("nombre"), result.getInt("id"), result.getInt("numero"),
							result.getDouble("saldo"));

				}
			} catch (Exception e) {
				System.out.println(e);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return usuario;
	}

}
