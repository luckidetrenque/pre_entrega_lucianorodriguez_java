package escuelaequitacion;

import java.util.ArrayList;

public class CrudCaballos extends CrudConsola<Caballo> {

    private final ArrayList<Caballo> caballos;
    private final ArrayList<Nivel> niveles;
    private final ArrayList<Alumno> alumnos;

    public CrudCaballos(ArrayList<Caballo> caballos, ArrayList<Alumno> alumnos, ArrayList<Nivel> niveles) {
        this.caballos = caballos;
        this.alumnos = alumnos;
        this.niveles = niveles;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre del caballo: ");
        String raza = leerTexto("Raza del caballo: ");
        int edad = leerEntero("Edad del caballo: ");
        String color = leerTexto("Color del caballo: ");
        String temperamento = leerTexto("Temperamento del caballo: ");
        System.out.println("Niveles disponibles:");
        for (Nivel n : niveles) {
            System.out.println(n.getId() + ") " + n.getNombre());
        }
        int idNivel = leerEntero("Elegí id de nivel: ");
        Nivel nivelRequerido = null;
        for (Nivel n : niveles) {
            if (n.getId() == idNivel) {
                nivelRequerido = n;
                break;
            }
        }
        String tipoCaballo = leerTexto("Tipo de caballo (Privado/Escuela): ");
        Alumno propietario = null;
        if (tipoCaballo.equalsIgnoreCase("Privado")) {
            String nombrePropietario = leerTexto("Nombre del propietario: ");

            for (Alumno a : alumnos) {
                if (a.getNombre().equalsIgnoreCase(nombrePropietario)) {
                    propietario = a;
                    break;
                }
            }
            propietario.setNombre(nombrePropietario);
        }
        caballos.add(new Caballo(nombre, raza, edad, temperamento, color, nivelRequerido, tipoCaballo, propietario));
        System.out.println("Caballo " + nombre + " creado con éxito.");
    }

    @Override
    public void listar() {
        if (caballos.isEmpty()) {
            System.out.println("(La lista de caballos está vacía)");
        } else {
            for (Caballo c : caballos) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("ID del caballo que se va a actualizar: ");
        for (Caballo c : caballos) {
            if (c.getId() == id) {
                String nuevoNombre = leerTexto("Nuevo nombre: ");
                String nuevoRaza = leerTexto("Nueva raza: ");
                int nuevaEdad = leerEntero("Nueva edad: ");
                String nuevoColor = leerTexto("Nuevo color: ");
                String nuevoTemperamento = leerTexto("Nuevo temperamento: ");
                Nivel nuevoNivelRequerido = new Nivel(leerTexto("Nuevo nivel requerido: "));

                c.setNombre(nuevoNombre);
                c.setRaza(nuevoRaza);
                c.setEdad(nuevaEdad);
                c.setColor(nuevoColor);
                c.setTemperamento(nuevoTemperamento);
                c.setNivelRequerido(nuevoNivelRequerido);
                System.out.println("Caballo con " + id + " actualizado con éxito: " + c);
                return;

            }
        }
        System.out.println("No existe el caballo con ID " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("ID del caballo que se va a eliminar: ");
        boolean eliminado = caballos.removeIf(c -> c.getId() == id);
        System.out
                .println(eliminado ? "Caballo con " + id + " actualizado con éxito"
                        : "No existe el caballo con ID " + id);
    }
}
