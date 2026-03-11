package Laboratorio;

public class Materia {
    String nombre;
    String sigla;
    public Materia(String nombre,String sigla){
        this.nombre=nombre;
        this.sigla=sigla;

    }
    public String getNombre() {
        return nombre;
    }
    public String getSigla() {
        return sigla;
    }
}
