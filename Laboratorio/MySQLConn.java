package LaboratorioArquitectura.Laboratorio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConn implements DatabaseConnection {

    @Override
    public Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/db_estudiants";
        String user="root";
        String password="";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("libreri no encontrada en dependencias");
        }

        return DriverManager.getConnection(url, user, password);
    }
    
}
