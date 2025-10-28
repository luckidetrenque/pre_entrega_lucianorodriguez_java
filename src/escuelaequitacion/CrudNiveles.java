package escuelaequitacion;

import java.util.ArrayList;

public class CrudNiveles extends CrudConsola<Nivel> {

    private final ArrayList<Nivel> niveles;

    public CrudNiveles(ArrayList<Nivel> niveles) {
        this.niveles = niveles;
    }

    @Override
    public void crear() {
        String nombre = leerTexto("Nombre del nuevo nivel: ");
        niveles.add(new Nivel(nombre));
        System.out.println("Nivel " + nombre + " creado con éxito.");
    }

    @Override
    public void listar() {
        if (niveles.isEmpty()) {
            System.out.println("(La lista de niveles está vacía)");
        } else {
            for (Nivel c : niveles) {
                System.out.println(c);
            }
        }
    }

    @Override
    public void actualizar() {
        int id = leerEntero("ID del nivel que se va a actualizar: ");
        for (Nivel c : niveles) {
            if (c.getId() == id) {
                String nuevo = leerTexto("Nuevo nombre: ");
                c.setNombre(nuevo);
                System.out.println("Nivel con " + id + " actualizado con éxito: " + c);
                return;
            }
        }
        System.out.println("No existe el nivel con ID " + id);
    }

    @Override
    public void eliminar() {
        int id = leerEntero("ID del nivel que se va a eliminar: ");
        boolean eliminado = niveles.removeIf(c -> c.getId() == id);
        System.out
                .println(eliminado ? "Nivel con " + id + " actualizado con éxito" : "No existe el nivel con ID " + id);
    }
}
