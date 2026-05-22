package org.braulioecheverria.models;
import org.braulioecheverria.interfaces.IActividad;

public class Alumno extends Persona implements IActividad{
    private String carrera;
    
    public Alumno(){
        super();
    }
   
    public Alumno(String nombres, String apellidos, Integer edad, String carrera){
        super(nombres, apellidos, edad);
        this.carrera = carrera;
    }
    
    public String getCarrera(){
        return carrera;
    }
    
    public void setCarrera(String carrera){
        this.carrera = carrera;
    }
    
    @Override
    public String toString(){
        return super.toString() + ", Carrera: " + carrera;
    }
    
    @Override
    public String obtenerRol(){
        return "Alumno de la carrera de: " + carrera;
    }

    @Override
    public void realizarActividad() {
        System.out.println("El alumno: " + getNombres() + " Está estudiando.");
    }
}
