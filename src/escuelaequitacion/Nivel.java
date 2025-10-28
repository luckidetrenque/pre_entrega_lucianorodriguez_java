package escuelaequitacion;

public class Nivel {

    private int idNivel;
    private String nombre; // Nivel del alumno o caballo (ej: "Principiante", "Intermedio", "Avanzado")

    private static int contador = 1;

    public Nivel(String nombre) {
        this.idNivel = contador++;
        this.nombre = nombre;
    }

    public int getId() {
        return idNivel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Nivel del Alumno{id=" + idNivel + ", nombre='" + nombre + "'}";
    }
}
