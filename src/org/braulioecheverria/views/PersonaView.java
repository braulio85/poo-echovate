package org.braulioecheverria.views;

import org.braulioecheverria.models.Persona;
import org.braulioecheverria.interfaces.IActividad;
import java.util.List;

public class PersonaView {

    public void mostrarPersona(Persona persona) {
        System.out.println(persona);
    }

    public void mostrarPersonas(List<Persona> personas) {
        for (Persona persona : personas) {
            mostrarPersona(persona);
        }
    }

    public void mostrarActividades(List<IActividad> actividades) {
        System.out.println("------- Demostración polimorfismo cada uno a su manera -------");
        for (IActividad actividad : actividades) {
            actividad.realizarActividad();
        }
    }

    public void mostrarRoles(List<Persona> personas) {
        System.out.println("Polimorfismo por abstracción");
        for (Persona persona : personas) {
            System.out.println(persona.obtenerRol());
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
