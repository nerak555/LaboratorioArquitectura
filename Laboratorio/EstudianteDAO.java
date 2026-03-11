package LaboratorioArquitectura.Laboratorio;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EstudianteDAO {
    private DatabaseConnection db;

 
    public EstudianteDAO(DatabaseConnection db) {
        this.db = db;
    }

    public void guardar(Estudiante est) {
       try (Connection con = db.getConnection()) {
            String sqlE = "INSERT INTO estudiantes VALUES (?,?,?,?,?)";
            PreparedStatement psE = con.prepareStatement(sqlE);
            psE.setString(1, est.getCi());
            psE.setString(2, est.getNombres());
            psE.setString(3, est.getApellido());
            psE.setInt(4, est.getCelular());
            psE.setString(5, est.getSexo());
            psE.executeUpdate();

            String sqlM = "INSERT INTO materias (ci_estudiante, nombre_materia, sigla) VALUES (?,?,?)";
            for (Materia m : est.getMateriasObjetos()) {
                PreparedStatement psM = con.prepareStatement(sqlM);
                psM.setString(1, est.getCi());
                psM.setString(2, m.getNombre());
                psM.setString(3, m.getSigla());
                psM.executeUpdate();
            }
            
            System.out.println("guardado");
        } catch (Exception e) {
            System.out.println("no se puede guardad" + e.getMessage());
        }
    }
}