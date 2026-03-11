package LaboratorioArquitectura.Laboratorio;

import java.util.*;

public class Registro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
    
        System.out.println("1. MySQL | 2. Postgres");
        DatabaseConnection db = (sc.nextInt() == 1) ? new MySQLConn() : new PostgreConn();
        EstudianteDAO dao = new EstudianteDAO(db);

   
        System.out.print("CI: "); String ci = sc.next();
        System.out.print("Nombre: "); String nom = sc.next();
        System.out.print("Apellido: "); String ape = sc.next();
        System.out.print("Celular: "); int cel = sc.nextInt();
        System.out.print("Sexo: "); String sex = sc.next();

      
        List<Materia> lista = new ArrayList<>();
        System.out.print("¿Cuántas materias?: ");
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) {
            System.out.print("Nombre Materia: "); String mNom = sc.next();
            System.out.print("Sigla: "); String mSig = sc.next();
            lista.add(new Materia(mNom, mSig));
        }

       
        Estudiante est = new Estudiante(cel, ci, nom, ape, sex, lista);
        dao.guardar(est);
    }
}