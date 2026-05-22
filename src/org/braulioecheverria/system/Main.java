package org.braulioecheverria.system;
import java.util.List;
import java.util.ArrayList;
import org.braulioecheverria.models.Alumno;
import org.braulioecheverria.models.Profesor;
import org.braulioecheverria.interfaces.IActividad;

public class Main {

    public static void main(String[] args) {     
        Alumno alumno1 = new Alumno("Braulio","Echeverria",40,"Informática");
        Alumno alumno2 = new Alumno("José", "Montufar", 25, "Mecánica");  
        Profesor profesor1 = new Profesor("Electrónica","Carlos","Maradiaga",40);
        
        System.out.println(alumno1);
        System.out.println(alumno2);
        System.out.println(profesor1);
        
        List<IActividad> actividades = new ArrayList<>();
        actividades.add(alumno1);
        actividades.add(alumno2);
        actividades.add(profesor1);
        
        System.out.println("------- Demostración polimorfismo cada uno a su manera -------");
        for (IActividad actividad : actividades){
            actividad.realizarActividad();
        }
        
        System.out.println("Polimorfismo por abstracción");
        System.out.println(alumno1.obtenerRol());
        System.out.println(alumno2.obtenerRol());
        System.out.println(profesor1.obtenerRol());
    }  
}
