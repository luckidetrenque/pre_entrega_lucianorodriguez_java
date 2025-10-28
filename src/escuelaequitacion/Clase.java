package escuelaequitacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Clase {
    private int id;
    private Profesor profesor;
    private Alumno alumno;
    private Caballo caballo;
    private LocalDateTime fechaHora;
    private int duracionMinutos; // Duración en minutos
    private String tipoClase; // "Iniciación", "Salto", "Doma", "Adiestramiento"
    private String estado; // "Programada", "En curso", "Completada", "Cancelada"
    private double costo; // Costo de la clase
    private String observaciones; // Observaciones al finalizar la clase

    private static int contador = 1;

    public Clase(Profesor profesor, Alumno alumno, Caballo caballo,
            LocalDateTime fechaHora, int duracionMinutos, String tipoClase, String estado, double costo) {

        this.profesor = profesor;
        this.alumno = alumno;
        this.caballo = caballo;
        this.fechaHora = fechaHora;
        this.duracionMinutos = duracionMinutos;
        this.tipoClase = tipoClase;
        this.costo = costo;
        this.estado = estado;
        this.observaciones = "";

        this.id = contador++;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Caballo getCaballo() {
        return caballo;
    }

    public void setCaballo(Caballo caballo) {
        this.caballo = caballo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getTipoClase() {
        return tipoClase;
    }

    public void setTipoClase(String tipoClase) {
        this.tipoClase = tipoClase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean puedeSerProgramada() {
        // Validar que el caballo pueda ser usado por este alumno
        if (!caballo.puedeSerUsadoPor(alumno)) {
            if (caballo.esPrivado()) {
                System.out.println("ERROR: El caballo " + caballo.getNombre() +
                        " es privado y pertenece a otro alumno");
            } else {
                System.out.println("ERROR: El caballo " + caballo.getNombre() +
                        " no está disponible");
            }
            return false;
        }

        // Validar si el alumno tiene caballo propio, debe usar ese
        if (alumno.tieneCaballoPropio() && !caballo.equals(alumno.getCaballoPropio())) {
            System.out.println("ADVERTENCIA: El alumno tiene caballo propio (" +
                    alumno.getCaballoPropio().getNombre() +
                    ") pero se está intentando asignar otro");
            return false;
        }

        // Validar estado de salud del caballo
        if (caballo.getEstadoSalud() != "Apto") {
            System.out.println("ERROR: El caballo no está en condiciones de salud aptas");
            return false;
        }

        // Validar compatibilidad de niveles
        if (!esCompatibleNivel()) {
            System.out.println("ERROR: El nivel del alumno no es compatible con el nivel del caballo");
            return false;
        }

        return true;
    }

    private boolean esCompatibleNivel() {
        Nivel nivelAlumno = alumno.getNivelAlumno();
        Nivel nivelCaballo = caballo.getNivelRequerido();

        // Alumno y caballo deben tener el mismo nivel
        if (nivelAlumno.getNombre() != nivelCaballo.getNombre()) {
            return false;
        }
        return true;
    }

    public String obtenerResumen() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fechaHoraStr = fechaHora.format(formatter);

        return "Clase ID: " + id +
                "\nProfesor: " + profesor.getNombreCompleto() +
                "\nAlumno: " + alumno.getNombreCompleto() +
                "\nCaballo: " + caballo.getNombre() +
                "\nFecha y Hora: " + fechaHoraStr +
                "\nDuración: " + duracionMinutos + " minutos" +
                "\nTipo de Clase: " + tipoClase +
                "\nEstado: " + estado +
                "\nCosto: $" + costo +
                "\nObservaciones: " + (observaciones.isEmpty() ? "Ninguna" : observaciones);
    }

    @Override
    public String toString() {
        return obtenerResumen();
    }

}