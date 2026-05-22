package org.braulioecheverria.models;

public abstract class Persona {
    private String nombres;
    private String apellidos;
    private Integer edad;
    
    public Persona(){
        
    }
    
    public Persona(String nombres, String apellidos, Integer edad){
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
    }
    
    public String getNombres(){
        return nombres;
    }
    
    public void setNombres(String nombres){
        this.nombres = nombres;
    }
    
    public String getApellidos(){
        return apellidos;
    }
    
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    public Integer getEdad(){
        return edad;
    }
    
    public void setEdad(Integer edad){
        this.edad = edad;
    }
    
    @Override
    public String toString(){
        return "Nombres: " + nombres + ", Apellidos: " + apellidos + ", Edad: " + edad;
    }
    
    public abstract String obtenerRol();
}
