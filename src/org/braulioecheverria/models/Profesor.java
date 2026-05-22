package org.braulioecheverria.models;
import org.braulioecheverria.interfaces.IActividad;

public class Profesor extends Persona implements IActividad{
    private String materia;

    public Profesor() {
    }

    public Profesor(String materia, String nombres, String apellidos, Integer edad) {
        super(nombres, apellidos, edad);
        this.materia = materia;
    }
    
    
    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }
    
    @Override
    public String obtenerRol(){
        return "Profesor del curso: " + materia;
    }

    @Override
    public void realizarActividad() {
        System.out.println("El profesor está enseñando: " + materia);
    }
}
