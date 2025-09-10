package DbFactoryClass;
import ConnectionInterface.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnectionFactory
{
    static connection con =new connection();
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(con.getUrl(), con.getusername(),con.getpassword());
    }
}
