package escuelaequitacion;

import java.util.ArrayList;

public class Main {
        public static void main(String[] args) {
                System.out.println("Bienvenido a la Escuela de Equitación");

                final ArrayList<Persona> personas = new ArrayList<>();
                final ArrayList<Caballo> caballos = new ArrayList<>();
                final ArrayList<Alumno> alumnos = new ArrayList<>();
                final ArrayList<Profesor> profesores = new ArrayList<>();
                final ArrayList<Clase> clases = new ArrayList<>();

                final ArrayList<Nivel> niveles = new ArrayList<>();

                niveles.add(new Nivel("Principiante"));
                niveles.add(new Nivel("Intermedio"));
                niveles.add(new Nivel("Avanzado"));

                final CrudPersonas crudPersonas = new CrudPersonas(personas, niveles);
                final CrudCaballos crudCaballos = new CrudCaballos(caballos, alumnos, niveles);
                final CrudClases crudClases = new CrudClases(clases, alumnos, profesores, caballos);
                final CrudNiveles crudNiveles = new CrudNiveles(niveles);

                int opcion;
                do {
                        System.out.println("\n=== Menú principal ===");
                        System.out.println("1) CRUD de Personas");
                        System.out.println("2) CRUD de Caballos");
                        System.out.println("3) CRUD de Clases");
                        System.out.println("4) CRUD de Niveles");
                        System.out.println("0) Salir");
                        System.out.print("Opción: ");
                        String linea = crudPersonas.scanner.nextLine();

                        try {
                                opcion = Integer.parseInt(linea.trim());
                        } catch (NumberFormatException e) {
                                opcion = -1;
                        }

                        switch (opcion) {
                                case 1 -> {
                                        int op;
                                        do {
                                                crudPersonas.mostrarOpciones();
                                                op = crudPersonas.leerEntero("");
                                                switch (op) {
                                                        case 1 -> crudPersonas.crear();
                                                        case 2 -> crudPersonas.listar();
                                                        case 3 -> crudPersonas.actualizar();
                                                        case 4 -> crudPersonas.eliminar();
                                                        case 0 -> System.out.println("Volviendo al menú principal...");
                                                        default -> System.out.println("Opción inválida");
                                                }
                                        } while (op != 0);
                                }
                                case 2 -> {
                                        int op;
                                        do {
                                                crudCaballos.mostrarOpciones();
                                                op = crudCaballos.leerEntero("");
                                                switch (op) {
                                                        case 1 -> crudCaballos.crear();
                                                        case 2 -> crudCaballos.listar();
                                                        case 3 -> crudCaballos.actualizar();
                                                        case 4 -> crudCaballos.eliminar();
                                                        case 0 -> System.out.println("Volviendo al menú principal...");
                                                        default -> System.out.println("Opción inválida");
                                                }
                                        } while (op != 0);
                                }
                                case 3 -> {
                                        int op;
                                        do {
                                                crudClases.mostrarOpciones();
                                                op = crudClases.leerEntero("");
                                                switch (op) {
                                                        case 1 -> crudClases.crear();
                                                        case 2 -> crudClases.listar();
                                                        case 3 -> crudClases.actualizar();
                                                        case 4 -> crudClases.eliminar();
                                                        case 0 -> System.out.println("Volviendo al menú principal...");
                                                        default -> System.out.println("Opción inválida");
                                                }
                                        } while (op != 0);
                                }
                                case 4 -> {
                                        int op;
                                        do {
                                                crudNiveles.mostrarOpciones();
                                                op = crudNiveles.leerEntero("");
                                                switch (op) {
                                                        case 1 -> crudNiveles.crear();
                                                        case 2 -> crudNiveles.listar();
                                                        case 3 -> crudNiveles.actualizar();
                                                        case 4 -> crudNiveles.eliminar();
                                                        case 0 -> System.out.println("Volviendo al menú principal...");
                                                        default -> System.out.println("Opción inválida");
                                                }
                                        } while (op != 0);
                                }
                                case 0 -> System.out.println("Saliste del menú principal");
                                default -> System.out.println("Opción inválida");
                        }
                } while (opcion != 0);
        }
}
