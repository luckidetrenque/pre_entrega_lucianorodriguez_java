package escuelaequitacion;

import java.time.LocalDate;
import java.util.ArrayList;

public class CrudClases extends CrudConsola<Clase> {

    private final ArrayList<Clase> clases;
    private final ArrayList<Profesor> profesores;
    private final ArrayList<Caballo> caballos;
    private final ArrayList<Alumno> alumnos;

    public CrudClases(ArrayList<Clase> clases, ArrayList<Alumno> alumnos, ArrayList<Profesor> profesores,
            ArrayList<Caballo> caballos) {
        this.clases = clases;
        this.profesores = profesores;
        this.alumnos = alumnos;
        this.caballos = caballos;
    }

    @Override
    public void crear() {
        // Mostrar lista de profesores
        System.out.println("Profesores disponibles:");
        for (int i = 0; i < profesores.size(); i++) {
            System.out.println((i + 1) + ". " + profesores.get(i).getNombreCompleto());
        }
        int indiceProfesor = leerEntero("Seleccione el número de profesor: ") - 1;
        Profesor profesor = profesores.get(indiceProfesor);

        // Mostrar lista de alumnos
        System.out.println("Alumnos disponibles:");
        for (int i = 0; i < alumnos.size(); i++) {
            System.out.println((i + 1) + ". " + alumnos.get(i).getNombreCompleto());
        }
        int indiceAlumno = leerEntero("Seleccione el número de alumno: ") - 1;
        Alumno alumno = alumnos.get(indiceAlumno);

        // Mostrar lista de caballos
        System.out.println("Caballos disponibles:");
        for (int i = 0; i < caballos.size(); i++) {
            System.out.println((i + 1) + ". " + caballos.get(i).getNombre());
        }
        int indiceCaballo = leerEntero("Seleccione el número de caballo: ") - 1;
        Caballo caballo = caballos.get(indiceCaballo);

        LocalDate fechaHora = leerFecha("Fecha y hora de la clase (YYYY-MM-DD HH:MM): ");
        int duracionMinutos = leerEntero("Duración en minutos: ");
        String tipoClase = leerTexto("Tipo de clase (Iniciación/Salto/Doma/Adiestramiento): ");
        String estado = leerTexto("Estado de la clase (Programada/En curso/Completada/Cancelada): ");
        double costo = leerDouble("Costo de la clase: ");

        clases.add(new Clase(profesor, alumno, caballo, fechaHora.atStartOfDay(), duracionMinutos, tipoClase, estado,
                costo));
        System.out.println("La clase " + alumno + "-" + caballo + "-" + profesor + " creada con éxito.");
    }

    @Override
    public void listar() {
        if (clases.isEmpty()) {
            System.out.println("(La lista de clases está vacía)");
        } else {
            for (Clase c : clases) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("ID de la clase que se va a actualizar: ");
        for (Clase c : clases) {
            if (c.getId() == id) {
                // Mostrar lista de profesores
                System.out.println("Profesores disponibles:");
                for (int i = 0; i < profesores.size(); i++) {
                    System.out.println((i + 1) + ". " + profesores.get(i).getNombreCompleto());
                }
                int indiceProfesor = leerEntero("Seleccione el número de profesor: ") - 1;
                Profesor nuevoProfesor = profesores.get(indiceProfesor);

                // Mostrar lista de alumnos
                System.out.println("Alumnos disponibles:");
                for (int i = 0; i < alumnos.size(); i++) {
                    System.out.println((i + 1) + ". " + alumnos.get(i).getNombreCompleto());
                }
                int indiceAlumno = leerEntero("Seleccione el número de alumno: ") - 1;
                Alumno nuevoAlumno = alumnos.get(indiceAlumno);

                // Mostrar lista de caballos
                System.out.println("Caballos disponibles:");
                for (int i = 0; i < caballos.size(); i++) {
                    System.out.println((i + 1) + ". " + caballos.get(i).getNombre());
                }
                int indiceCaballo = leerEntero("Seleccione el número de caballo: ") - 1;
                Caballo nuevoCaballo = caballos.get(indiceCaballo);

                LocalDate nuevaFechaHora = leerFecha("Nueva fecha y hora de la clase (YYYY-MM-DD HH:MM): ");
                int nuevaDuracionMinutos = leerEntero("Nueva duración en minutos: ");
                String nuevoTipoClase = leerTexto("Nuevo tipo de clase (Iniciación/Salto/Doma/Adiestramiento): ");
                String nuevoEstado = leerTexto("Nuevo estado de la clase (Programada/En curso/Completada/Cancelada): ");
                double nuevoCosto = leerDouble("Nuevo costo de la clase: ");

                c.setProfesor(nuevoProfesor);
                c.setAlumno(nuevoAlumno);
                c.setCaballo(nuevoCaballo);
                c.setFechaHora(nuevaFechaHora.atStartOfDay());
                c.setDuracionMinutos(nuevaDuracionMinutos);
                c.setTipoClase(nuevoTipoClase);
                c.setEstado(nuevoEstado);
                c.setCosto(nuevoCosto);

                System.out.println("Clase con " + id + " actualizado con éxito: " + c);
                return;

            }
        }
        System.out.println("No existe la clase con ID " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("ID de la clase que se va a eliminar: ");
        boolean eliminado = clases.removeIf(c -> c.getId() == id);
        System.out
                .println(eliminado ? "Clase con " + id + " actualizada con éxito"
                        : "No existe la clase con ID " + id);
    }
}
