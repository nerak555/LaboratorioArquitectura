package Laboratorio;


import java.util.ArrayList;
import java.util.List;

public class Estudiante {
    private int celular;
    private String  ci;
    private String nombres;
    private String apellido;
    private String sexo;
    private List <Materia> materias= new ArrayList<>();  
    public Estudiante(){

    }
    public Estudiante(int celular,String ci, String nombres, String apellido, String sexo, List<Materia> materias){
        this.ci=ci;
        this.celular=celular;
        this.nombres=nombres;
        this.apellido=apellido;
        this.sexo=sexo;
        this.materias=materias;

    }
    public String getCi() {
        return ci;
    }
    public String getSexo() {
        return sexo;
    }
    public String getApellido() {
        return apellido;
    }
    public int getCelular() {
        return celular;
    }
    public String getNombres() {
        return nombres;
    }
    public List<Materia> getMateriasObjetos(){
        return materias;
    }

}