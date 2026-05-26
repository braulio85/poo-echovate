package org.braulioecheverria.system;
import org.braulioecheverria.controllers.PersonaController;

public class Main {

    public static void main(String[] args) {
        PersonaController controller = new PersonaController();
        controller.mostrarMenuPrincipal();
    }
}
