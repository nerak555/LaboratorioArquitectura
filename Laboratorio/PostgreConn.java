package LaboratorioArquitectura.Laboratorio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgreConn implements DatabaseConnection {

    @Override
    public Connection getConnection() throws SQLException {
        // Postgres usa el puerto 5432
        String url = "jdbc:postgresql://localhost:5433/bd_estudiantes";
        String user = "postgres"; 
        String password = "admin123"; 

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el Driver de PostgreSQL.");
        }

        return DriverManager.getConnection(url, user, password);
    }
}