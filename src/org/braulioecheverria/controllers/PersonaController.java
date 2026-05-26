package org.braulioecheverria.controllers;

import java.util.ArrayList;
import java.util.List;
import org.braulioecheverria.interfaces.IActividad;
import org.braulioecheverria.models.Alumno;
import org.braulioecheverria.models.Persona;
import org.braulioecheverria.models.Profesor;
import org.braulioecheverria.views.PersonaView;
import org.braulioecheverria.utils.ScannerSingleton;
import java.util.Scanner;

public class PersonaController {
    private final PersonaView view;
    private final List<Persona> personas;
    private final List<IActividad> actividades;
    private final Scanner scanner;

    public PersonaController() {
        this.view = new PersonaView();
        this.personas = new ArrayList<>();
        this.actividades = new ArrayList<>();
        this.scanner = ScannerSingleton.getInstance().getScanner();
    }

    public void mostrarMenuPrincipal() {
        int opcion;
        do {
            view.mostrarMensaje("\n=== MENÚ PRINCIPAL ===");
            view.mostrarMensaje("1. Crear Alumno");
            view.mostrarMensaje("2. Crear Profesor");
            view.mostrarMensaje("3. Mostrar todas las personas");
            view.mostrarMensaje("4. Mostrar actividades");
            view.mostrarMensaje("5. Mostrar roles");
            view.mostrarMensaje("0. Salir");
            view.mostrarMensaje("Seleccione una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch(opcion) {
                case 1:
                    crearAlumno();
                    break;
                case 2:
                    crearProfesor();
                    break;
                case 3:
                    mostrarPersonas();
                    break;
                case 4:
                    mostrarActividades();
                    break;
                case 5:
                    mostrarRoles();
                    break;
                case 0:
                    view.mostrarMensaje("Saliendo...");
                    break;
                default:
                    view.mostrarMensaje("Opción no válida");
            }
        } while(opcion != 0);
    }

    public void crearAlumno() {
        view.mostrarMensaje("\n--- CREAR ALUMNO ---");
        view.mostrarMensaje("Nombres: ");
        String nombres = scanner.nextLine();
        view.mostrarMensaje("Apellidos: ");
        String apellidos = scanner.nextLine();
        view.mostrarMensaje("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        view.mostrarMensaje("Carrera: ");
        String carrera = scanner.nextLine();
        
        Alumno alumno = new Alumno(nombres, apellidos, edad, carrera);
        personas.add(alumno);
        actividades.add(alumno);
        view.mostrarMensaje("Alumno creado exitosamente!");
    }

    public void crearProfesor() {
        view.mostrarMensaje("\n--- CREAR PROFESOR ---");
        view.mostrarMensaje("Materia: ");
        String materia = scanner.nextLine();
        view.mostrarMensaje("Nombres: ");
        String nombres = scanner.nextLine();
        view.mostrarMensaje("Apellidos: ");
        String apellidos = scanner.nextLine();
        view.mostrarMensaje("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        
        Profesor profesor = new Profesor(materia, nombres, apellidos, edad);
        personas.add(profesor);
        actividades.add(profesor);
        view.mostrarMensaje("Profesor creado exitosamente!");
    }

    public void mostrarPersonas() {
        view.mostrarPersonas(personas);
    }

    public void mostrarActividades() {
        view.mostrarActividades(actividades);
    }

    public void mostrarRoles() {
        view.mostrarRoles(personas);
    }

    public void ejecutarDemo() {
        inicializarDatos();
        mostrarPersonas();
        mostrarActividades();
        mostrarRoles();
    }

    private void inicializarDatos() {
        Alumno alumno1 = new Alumno("Braulio", "Echeverria", 40, "Informática");
        Alumno alumno2 = new Alumno("José", "Montufar", 25, "Mecánica");
        Profesor profesor1 = new Profesor("Electrónica", "Carlos", "Maradiaga", 40);

        personas.add(alumno1);
        personas.add(alumno2);
        personas.add(profesor1);

        actividades.add(alumno1);
        actividades.add(alumno2);
        actividades.add(profesor1);
    }
}
