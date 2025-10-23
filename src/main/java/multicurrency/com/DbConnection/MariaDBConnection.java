package multicurrency.com.DbConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MariaDBConnection {
	
	@Value("${spring.datasource.url}")
	String jdbcConUrl;
	@Value("${spring.datasource.username}")
	String uname;
	@Value("${spring.datasource.password}")
	String pass;
	@Value("${spring.datasource.driver-class-name}")
	String driverName;
	
    public Connection getDbConnection() {
       // JDBC URL format for MariaDB
      //  String jdbcURL = "jdbc:mariadb://localhost:3306/multicurrencydb";
      // String username = "root";
      //  String password = "K@vi1991";

        Connection conn = null;

        try {
            // Load MariaDB JDBC Driver
            Class.forName("org.mariadb.jdbc.Driver");

            // Establish connection
            conn = DriverManager.getConnection(jdbcConUrl, uname, pass);
            System.out.println("Connected to MariaDB successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("MariaDB JDBC Driver not found. Add mariadb-java-client.jar to classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
