package ec.com.llopez.pagoServicios.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import ec.com.llopez.pagoServicios.model.Catalogo;

public class CatalogoDAO {
	
	private static final String QUERYCATALOGO="SELECT * FROM prueba.catalogo where codigo=?";

	public List<Catalogo> obtenerCatalogo(String codigo){
		
			List<Catalogo> listCatalogo= new ArrayList<Catalogo>();			
			try(Connection conn = DatabaseConnection.getConnection();
					PreparedStatement prepare= conn.prepareStatement(QUERYCATALOGO);) {				
				prepare.setString(1, codigo);	
				
				try(ResultSet result= prepare.executeQuery();) {
					while (result.next()) {
						listCatalogo.add(new Catalogo(result.getInt("id"), result.getString("codigo"), result.getString("nombre")));						
					}					
				} catch (Exception e) {
					System.out.println(e);
					
				}
			} catch (Exception e) {
				System.out.println(e);
			}
			
			return listCatalogo;
		}
}
