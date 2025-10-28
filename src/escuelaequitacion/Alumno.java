package escuelaequitacion;

import java.time.LocalDate;

public class Alumno extends Persona {
    private LocalDate fechaInscripcion;
    private Nivel nivelAlumno;
    private int horasClase; // Horas de clase por semana
    private boolean tipoAlumno; // true si tiene caballo propio, false si no tiene caballo propio
    private Caballo caballoPropio; // null si no tiene caballo propio
    private boolean cuotaPagada; // true si la cuota está pagada, false si no

    public Alumno(int dni, String nombre, String apellido, LocalDate fechaNacimiento, int telefono, String email,
            LocalDate fechaInscripcion, Nivel nivelAlumno, int horasClase, boolean tipoAlumno,
            Caballo caballoPropio, boolean cuotaPagada) {
        super(dni, nombre, apellido, fechaNacimiento, telefono, email);
        this.fechaInscripcion = fechaInscripcion;
        this.nivelAlumno = nivelAlumno;
        this.horasClase = horasClase;
        this.tipoAlumno = tipoAlumno;
        this.caballoPropio = caballoPropio != null ? caballoPropio : null;
        this.cuotaPagada = cuotaPagada;
    }

    // Getters y Setters
    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public Nivel getNivelAlumno() {
        return nivelAlumno;
    }

    public void setNivelAlumno(Nivel nivelAlumno) {
        this.nivelAlumno = nivelAlumno;
    }

    public int getHorasClase() {
        return horasClase;
    }

    public void setHorasClase(int horasClase) {
        this.horasClase = horasClase;
    }

    public boolean tieneCaballoPropio() {
        return tipoAlumno; // true si tiene caballo propio, false si no tiene caballo propio
    }

    public void setTipoAlumno(boolean tipoAlumno) {
        this.tipoAlumno = tipoAlumno;
    }

    public Caballo getCaballoPropio() {
        return caballoPropio;
    }

    public void setCaballoPropio(Caballo caballoPropio) {
        this.caballoPropio = caballoPropio;
    }

    public boolean tieneCuotaPagada() {
        return cuotaPagada;
    }

    public void setCuotaPagada(boolean cuotaPagada) {
        this.cuotaPagada = cuotaPagada;
    }

    public boolean tienerCaballoPropio() {
        return caballoPropio != null;
    }

    public void asignarCaballoPropio(Caballo caballo) {
        this.caballoPropio = caballo;
        this.tipoAlumno = true;
    }

    @Override
    public String obtenerRol() {
        return "Alumno";
    };

    @Override
    public double calcularPago() {
        double cuotaBase = 1000.0; // Pago base mensual
        if (tipoAlumno) { // Si tiene caballo propio
            cuotaBase += 500.0; // Cargo adicional por mantenimiento
        }
        return cuotaBase;
    };

    @Override
    public String mostrarInformacion() {
        return "Alumno:" +
                super.toString() +
                "\n Fecha de Inscripción: " + fechaInscripcion +
                "\n Nivel del alumno: " + nivelAlumno.getNombre() +
                "\n Horas de clases: " + horasClase +
                "\n Tiene caballo propio?: " + (tipoAlumno ? "Si" : "No, es de la Escuela") +
                "\n Caballo: " + (caballoPropio != null ? caballoPropio.getNombre() : "Nombre caballo") +
                "\n Cuota pagada?: " + (tieneCuotaPagada() == true ? "Si" : "No");
    };

    @Override
    public String toString() {
        return mostrarInformacion();
    }

}