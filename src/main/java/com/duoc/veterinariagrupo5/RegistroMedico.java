package com.duoc.veterinariagrupo5;

public class RegistroMedico {
    private String nombreMascota;
    private String diagnostico;
    private String tratamiento;
    private String medicamentosRecetados;
    private String notasMedicas;

    public RegistroMedico() {}

    public RegistroMedico(String nombreMascota, String diagnostico, String tratamiento, String medicamentosRecetados, String notasMedicas) {
        this.nombreMascota = nombreMascota;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.medicamentosRecetados = medicamentosRecetados;
        this.notasMedicas = notasMedicas;
    }

    public String getNombreMascota() { return nombreMascota; }
    public void setNombreMascota(String nombreMascota) { this.nombreMascota = nombreMascota; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public String getTratamiento() { return tratamiento; }
    public void setTratamiento(String tratamiento) { this.tratamiento = tratamiento; }
    public String getMedicamentosRecetados() { return medicamentosRecetados; }
    public void setMedicamentosRecetados(String medicamentosRecetados) { this.medicamentosRecetados = medicamentosRecetados; }
    public String getNotasMedicas() { return notasMedicas; }
    public void setNotasMedicas(String notasMedicas) { this.notasMedicas = notasMedicas; }
}
