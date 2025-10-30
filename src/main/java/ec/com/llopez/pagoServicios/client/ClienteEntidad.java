package ec.com.llopez.pagoServicios.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.Gson;

import ec.com.llopez.pagoServicios.response.ConsultaResponse;

public class ClienteEntidad {
	
	public ConsultaResponse consultarInformacion(String numContrato) {
		
		ConsultaResponse pago = new ConsultaResponse(0, numContrato, null);
		
		try {
			String url="http://localhost:8090/entidad/"+numContrato;
			HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Accept", "application/json");
			 if (connection.getResponseCode() == 200) {
				 BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	                StringBuilder response = new StringBuilder();
	                String line;
	                
	                while ((line = reader.readLine()) != null) {
	                    response.append(line);
	                }
	                
	                reader.close();	                
	                Gson gson= new Gson();
	                pago = gson.fromJson(response.toString(), ConsultaResponse.class);
	                
			 }else{
				 pago.setCodigo(connection.getResponseCode());
				 pago.setMensaje("ERROR AL CONSULTAR EL CONTRATO");				 
			 }
			 
			 connection.disconnect();
		} catch (Exception e) {
			System.out.println(e);
		}
		
		return pago;
	}

}
