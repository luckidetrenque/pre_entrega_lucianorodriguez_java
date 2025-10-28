package escuelaequitacion;

import java.time.LocalDate;
import java.time.Period;

public abstract class Persona {

    private int id;
    private int dni;
    private String nombre;
    private String apellido;
    protected LocalDate fechaNacimiento;
    private int telefono;
    private String email;

    private static int contador = 1;

    public Persona(int dni, String nombre, String apellido, LocalDate fechaNacimiento, int telefono, String email) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.email = email;

        this.id = contador++;
    }

    public int getId() {
        return id;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int calcularEdad() {
        LocalDate fechaActual = LocalDate.now();
        Period periodo = Period.between(fechaNacimiento, fechaActual);
        int edad = periodo.getYears();
        return edad;
    }

    public abstract String obtenerRol();

    public abstract double calcularPago();

    public abstract String mostrarInformacion();

    @Override
    public String toString() {
        return "\n ID: " + id +
                "\n DNI: " + dni +
                "\n Nombre: " + nombre +
                "\n Apellido: " + apellido +
                "\n Fecha de nacimiento: " + fechaNacimiento +
                "\n Edad: " + calcularEdad() + " años" +
                "\n Teléfono: " + telefono +
                "\n Email: " + email;
    }

}
