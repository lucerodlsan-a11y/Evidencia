package org.example;

import java.time.LocalDateTime;

public class Cita {
    String id;
    LocalDateTime fecha;
    String doctorId;
    String pacienteId;

    public Cita(String id, LocalDateTime fecha, String doctor, String paciente) {
        this.id = id;
        this.fecha = fecha;
        this.doctorId = doctor;
        this.pacienteId = paciente;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(String pacienteId) {
        this.pacienteId = pacienteId;
    }
}
