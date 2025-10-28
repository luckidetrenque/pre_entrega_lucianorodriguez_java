package escuelaequitacion;

public class Caballo {
    private int id;
    private String nombre;
    private String raza; // "Pura Sangre", "Árabe", "Cuarto de Milla"
    private int edad;
    private String color; // "Castaño", "Alazán", "Tordillo"
    private String temperamento; // "Tranquilo", "Nervioso", "Equilibrado"
    private Nivel nivelRequerido; // Nivel necesario para montar el caballo "Principiante", "Intermedio",
                                  // "Avanzado"
    private String estadoSalud; // "Apto", "Enfermo", "Convaleciente"
    private boolean disponible; // true si está disponible para clases, false si no
    private String tipoCaballo; // "Escuela" Caballo propiedad de la escuela o "Privado" Caballo propiedad de un
                                // alumno
    private Alumno propietario; // null si es de la escuela

    private static int contador = 1;

    public Caballo(String nombre, String raza, int edad, String color,
            String temperamento, Nivel nivelRequerido, String tipoCaballo, Alumno propietario) {
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.color = color;
        this.temperamento = temperamento;
        this.nivelRequerido = nivelRequerido;
        this.estadoSalud = "Apto";
        this.disponible = true;
        this.tipoCaballo = tipoCaballo;
        this.propietario = propietario != null ? propietario : null;

        this.id = contador++;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTemperamento() {
        return temperamento;
    }

    public void setTemperamento(String temperamento) {
        this.temperamento = temperamento;
    }

    public Nivel getNivelRequerido() {
        return nivelRequerido;
    }

    public void setNivelRequerido(Nivel nivelRequerido) {
        this.nivelRequerido = nivelRequerido;
    }

    public String getEstadoSalud() {
        return estadoSalud;
    }

    public void setEstadoSalud(String estadoSalud) {
        this.estadoSalud = estadoSalud;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getTipoCaballo() {
        return tipoCaballo;
    }

    public void setTipoCaballo(String tipoCaballo) {
        this.tipoCaballo = tipoCaballo;
    }

    public Alumno getPropietario() {
        return propietario;
    }

    public void setPropietario(Alumno propietario) {
        this.propietario = propietario;
    }

    public void marcarComoNoDisponible() {
        this.disponible = false;
    }

    public void marcarComoDisponible() {
        this.disponible = true;
    }

    public boolean puedeSerUsadoPor(Alumno alumno) {
        // Verificar si el caballo es privado y pertenece al alumno
        if (this.tipoCaballo.equals("Privado")) {
            return this.propietario != null && this.propietario.equals(alumno);
        }
        // Si es de la escuela, cualquier alumno puede usarlo
        return true;
    }

    public boolean esPrivado() {
        return this.tipoCaballo.equals("Privado");
    }

    @Override
    public String toString() {
        return "Caballo:" +
                "\n Nombre: " + nombre +
                "\n Raza: " + raza +
                "\n Edad: " + edad + " años" +
                "\n Color: " + color +
                "\n Temperamento: " + temperamento +
                "\n Nivel requerido: " + nivelRequerido.getNombre() +
                "\n Estado de salud: " + estadoSalud +
                "\n Está disponible?: " + (estaDisponible() ? "Si" : "No") +
                "\n Caballo privado o de escuela: " + tipoCaballo +
                "\n Propietario: "
                + (propietario != null ? propietario.getNombre() + " " + propietario.getApellido() : "Escuela");
    }

}