package escuelaequitacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Profesor extends Persona {
    private String especialidad; // Especialidad del profesor "Doma Clásica", "Salto", "Doma Vaquera",
                                 // "Endurance", "General", "Especialista en Principiantes"
    private int experienciaAnios;
    private List<Nivel> nivelesQueImparte; // Niveles que el profesor puede impartir
    private double salarioMensual;
    private List<String> certificaciones; // Lista de certificaciones del profesor
    private boolean activo; // true si el profesor está activo, false si no

    public Profesor(int dni, String nombre, String apellido, LocalDate fechaNacimiento, int telefono, String email,
            String especialidad, int experienciaAnios, List<Nivel> nivelesQueImparte,
            double salarioMensual, List<String> certificaciones, boolean activo) {
        super(dni, nombre, apellido, fechaNacimiento, telefono, email);
        this.especialidad = especialidad;
        this.experienciaAnios = experienciaAnios;
        this.nivelesQueImparte = new ArrayList<>(nivelesQueImparte);
        this.salarioMensual = salarioMensual;
        this.certificaciones = new ArrayList<>(certificaciones);
        this.activo = activo;
    }

    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public String getEspecialidadDescripcion() {
        return especialidad;
    }

    public int getExperienciaAnios() {
        return experienciaAnios;
    }

    public void setExperienciaAnios(int experienciaAnios) {
        this.experienciaAnios = experienciaAnios;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public List<String> getCertificaciones() {
        return new ArrayList<>(certificaciones);
    }

    public List<Nivel> getNivelesQueImparte() {
        return new ArrayList<>(nivelesQueImparte);
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setNivelesQueImparte(List<Nivel> nivelesQueImparte) {
        this.nivelesQueImparte = nivelesQueImparte;
    }

    public void setCertificaciones(List<String> certificaciones) {
        this.certificaciones = certificaciones;
    }

    public boolean estaActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean puedeEnseñarNivel(Nivel nivel) {
        return nivelesQueImparte.contains(nivel); // Verifica si el profesor puede dar clases a un nivel específico
    }

    public boolean esCompatibleCon(Alumno alumno) {
        return activo && puedeEnseñarNivel(alumno.getNivelAlumno()); // Verifica si el profesor es compatible con un
                                                                     // alumno
    }

    public void agregarCertificacion(String certificacion) {
        if (!certificaciones.contains(certificacion)) {
            certificaciones.add(certificacion); // Agrega una certificación al profesor
        }
    }

    public double calcularBonificacionExperiencia() {
        if (experienciaAnios >= 10) {
            return salarioMensual * 0.20; // 20% si tiene 10+ años de experiencia
        } else if (experienciaAnios >= 5) {
            return salarioMensual * 0.10; // 10% si tiene 5-9 años de experiencia
        }
        return 0;
    }

    @Override
    public String obtenerRol() {
        return "Profesor";
    }

    @Override
    public double calcularPago() {
        return salarioMensual + calcularBonificacionExperiencia(); // Pago mensual más bonificación por experiencia
    }

    @Override
    public String mostrarInformacion() {
        return "Profesor:" +
                super.toString() +
                "\n Especialidad: " + especialidad +
                "\n Años de experiencia: " + experienciaAnios +
                "\n Niveles: " + getNivelesQueImparte() +
                "\n Salrio: " + salarioMensual +
                "\n Certificaciones: " + certificaciones +
                "\n Esta en actividad?: " + (activo ? "Si" : "No");
    }

    @Override
    public String toString() {
        return mostrarInformacion();
    }

}