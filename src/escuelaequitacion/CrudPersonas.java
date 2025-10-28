package escuelaequitacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CrudPersonas extends CrudConsola<Persona> {

    private final ArrayList<Persona> personas;
    private final ArrayList<Nivel> niveles;

    public CrudPersonas(ArrayList<Persona> personas, ArrayList<Nivel> niveles) {
        this.personas = personas;
        this.niveles = niveles;
    }

    @Override
    public void crear() {
        System.out.println("1) Crear Alumno");
        System.out.println("2) Crear Profesor");
        int op = leerEntero("Elija una opción: ");

        if (op == 1) {
            int dni = leerEntero("DNI: ");
            String nombre = leerTexto("Nombre: ");
            String apellido = leerTexto("Apellido: ");
            LocalDate fechaNacimiento = leerFecha("Fecha de Nacimiento (YYYY-MM-DD): ");
            int telefono = leerEntero("Teléfono: ");
            String email = leerTexto("Email: ");
            LocalDate fechaInscripcion = leerFecha("Fecha de Inscripción (YYYY-MM-DD): ");
            System.out.println("Niveles disponibles:");
            for (Nivel n : niveles) {
                System.out.println(n.getId() + ") " + n.getNombre());
            }
            int idNivel = leerEntero("Elegí id de nivel: ");
            Nivel nivelAlumno = null;
            for (Nivel n : niveles) {
                if (n.getId() == idNivel) {
                    nivelAlumno = n;
                    break;
                }
            }
            int horasClase = leerEntero("Horas de clase por semana: ");
            boolean tipoAlumno = leerEntero("¿Tiene caballo propio? 1=Sí / 0=No: ") == 1;
            Caballo caballoPropio = null;
            if (tipoAlumno) {
                String nombreCaballo = leerTexto("Nombre del caballo: ");
                String raza = leerTexto("Raza del caballo: ");
                int edad = leerEntero("Edad del caballo: ");
                String temperamento = leerTexto("Temperamento del caballo: ");
                String color = leerTexto("Color del caballo: ");
                caballoPropio = new Caballo(nombreCaballo, raza, edad, temperamento, color, nivelAlumno, "Propio",
                        null);
            }
            boolean cuotaPagada = leerEntero("¿Cuota pagada? 1=Sí / 0=No: ") == 1;
            personas.add(new Alumno(dni, nombre, apellido, fechaNacimiento, telefono, email,
                    fechaInscripcion, nivelAlumno, horasClase, tipoAlumno,
                    caballoPropio, cuotaPagada));
            System.out.println("Alumno creado.");
        } else if (op == 2) {
            int dni = leerEntero("DNI: ");
            String nombre = leerTexto("Nombre: ");
            String apellido = leerTexto("Apellido: ");
            LocalDate fechaNacimiento = leerFecha("Fecha de Nacimiento (YYYY-MM-DD): ");
            int telefono = leerEntero("Teléfono: ");
            String email = leerTexto("Email: ");
            String especialidad = leerTexto("Especialidad: ");
            int añosExperiencia = leerEntero("Años de experiencia: ");
            System.out.println("Niveles que puede enseñar:");
            ArrayList<Nivel> nivelesEnsenar = new ArrayList<>();
            for (Nivel n : niveles) {
                System.out.println(n.getId() + ") " + n.getNombre());
            }
            String nivelesInput = leerTexto("Ingrese los IDs de los niveles separados por comas: ");
            String[] nivelesIds = nivelesInput.split(",");
            for (String idStr : nivelesIds) {
                int id = Integer.parseInt(idStr.trim());
                for (Nivel n : niveles) {
                    if (n.getId() == id) {
                        nivelesEnsenar.add(n);
                        break;
                    }
                }
            }
            double salario = leerDouble("Salario: ");
            personas.add(new Profesor(dni, nombre, apellido, fechaNacimiento, telefono, email,
                    especialidad, añosExperiencia, nivelesEnsenar, salario, new ArrayList<>(), true));
            System.out.println("Profesor creado.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    @Override
    public void listar() {
        if (personas.isEmpty()) {
            System.out.println("(No hay alumnos ni profesores en la lista.)");
        } else {
            for (Persona p : personas) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("ID del alumno o profesor: ");
        for (Persona p : personas) {
            if (p.getId() == id) {
                int dni = leerEntero("Nuevo DNI: ");
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                String nuevoApellido = leerTexto("Nuevo apellido: ");
                LocalDate fechaNacimiento = leerFecha("Nueva fecha de nacimiento (YYYY-MM-DD): ");
                String email = leerTexto("Nuevo email: ");
                int telefono = leerEntero("Nuevo teléfono: ");

                p.setDni(dni);
                p.setNombre(nuevoNombre);
                p.setApellido(nuevoApellido);
                p.setFechaNacimiento(fechaNacimiento);
                p.setEmail(email);
                p.setTelefono(telefono);

                if (p instanceof Alumno) {
                    LocalDate fechaInscripcion = leerFecha("Nueva fecha de inscripción (YYYY-MM-DD): ");
                    Nivel nivelAlumno = ((Alumno) p).getNivelAlumno();
                    int idNivel = leerEntero("Elegí id de nivel: ");
                    for (Nivel n : niveles) {
                        if (n.getId() == idNivel) {
                            nivelAlumno = n;
                            break;
                        }
                    }
                    int horasClase = leerEntero("Nuevas horas de clase por semana: ");
                    boolean tipoAlumno = leerEntero("¿Tiene caballo propio? 1=Sí / 0=No: ") == 1;
                    Caballo caballoPropio = null;
                    if (tipoAlumno) {
                        String nombreCaballo = leerTexto("Nombre del caballo: ");
                        String raza = leerTexto("Raza del caballo: ");
                        int edad = leerEntero("Edad del caballo: ");
                        String temperamento = leerTexto("Temperamento del caballo: ");
                        String color = leerTexto("Color del caballo: ");
                        caballoPropio = new Caballo(nombreCaballo, raza, edad, temperamento, color, nivelAlumno,
                                "Propio", null);
                    }
                    boolean cuotaPagada = leerEntero("¿Cuota pagada? 1=Sí / 0=No: ") == 1;

                    ((Alumno) p).setHorasClase(horasClase);
                    ((Alumno) p).setTipoAlumno(tipoAlumno);
                    ((Alumno) p).setCaballoPropio(caballoPropio);
                    ((Alumno) p).setCuotaPagada(cuotaPagada);
                    ((Alumno) p).setFechaInscripcion(fechaInscripcion);
                    ((Alumno) p).setNivelAlumno(nivelAlumno);

                }

                if (p instanceof Profesor) {
                    String especialidad = leerTexto("Nueva especialidad: ");
                    int añosExperiencia = leerEntero("Nuevos años de experiencia: ");
                    List<Nivel> nivelesQueImparte = ((Profesor) p).getNivelesQueImparte();
                    System.out.println("Niveles que puede enseñar:");
                    for (Nivel n : niveles) {
                        System.out.println(n.getId() + ") " + n.getNombre());
                    }
                    String nivelesInput = leerTexto("Ingrese los IDs de los niveles separados por comas: ");
                    String[] nivelesIds = nivelesInput.split(",");
                    nivelesQueImparte.clear();
                    for (String idStr : nivelesIds) {
                        int idNivel = Integer.parseInt(idStr.trim());
                        for (Nivel n : niveles) {
                            if (n.getId() == idNivel) {
                                nivelesQueImparte.add(n);
                                break;
                            }
                        }
                    }

                    double salario = leerDouble("Nuevo salario: ");
                    List<String> certificaciones = ((Profesor) p).getCertificaciones();
                    boolean activo = leerEntero("¿Está activo? 1=Sí / 0=No: ") == 1;

                    ((Profesor) p).setEspecialidad(especialidad);
                    ((Profesor) p).setExperienciaAnios(añosExperiencia);
                    ((Profesor) p).setNivelesQueImparte(nivelesQueImparte);
                    ((Profesor) p).setSalarioMensual(salario);
                    ((Profesor) p).setCertificaciones(certificaciones);
                    ((Profesor) p).setActivo(activo);

                }

                System.out.println("Actualizado: " + p);
                return;
            }
        }
        System.out.println("No se encontró el alumno o profesor con ID " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("ID del alumno o profesor a eliminar: ");
        boolean eliminado = personas.removeIf(p -> p.getId() == id);
        System.out.println(eliminado ? "Alumno/profesor eliminado." : "No existe ese id.");
    }
}
