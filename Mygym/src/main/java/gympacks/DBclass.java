
package gympacks;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBclass {

    public static Connection getConnection() throws Exception {

    	String host = System.getenv("TIDB_HOST");
    	String username = System.getenv("TIDB_USER");
    	String password = System.getenv("TIDB_PASSWORD");
    	
        String url = "jdbc:mysql://" + host +
                ":4000/Mygym?sslMode=VERIFY_IDENTITY";

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(url, username, password);
    }
}