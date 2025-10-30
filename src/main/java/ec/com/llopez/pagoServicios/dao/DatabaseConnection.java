package ec.com.llopez.pagoServicios.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {
	private static Connection connection;
	
	  public static Connection getConnection() throws Exception {
	        if (connection == null || connection.isClosed()) {
	            Properties props = new Properties();
	            try (InputStream input = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
	                if (input == null) {
	                    throw new RuntimeException("No se encontró el archivo db.properties");
	                }
	                props.load(input);
	            }

	            String url = props.getProperty("db.url");
	            String user = props.getProperty("db.user");
	            String password = props.getProperty("db.password");

	            connection = DriverManager.getConnection(url, user, password);
	        }
	        return connection;
	    }
}
