package com.duoc.veterinariagrupo5;

public class Cita {
    private String fecha;
    private String hora;
    private String motivo;
    private String veterinario;
    private String paciente;

    public Cita() {}

    public Cita(String fecha, String hora, String motivo, String veterinario, String paciente) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.veterinario = veterinario;
        this.paciente = paciente;
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getVeterinario() { return veterinario; }
    public void setVeterinario(String veterinario) { this.veterinario = veterinario; }
    public String getPaciente() { return paciente; }
    public void setPaciente(String paciente) { this.paciente = paciente; }
}
