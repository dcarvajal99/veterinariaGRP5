package com.duoc.veterinariagrupo5;

public class Factura {
    private String nombreMascota;
    private String serviciosPrestados;
    private String medicamentosAdministrados;
    private double cargosAdicionales;
    private double montoTotal;

    public Factura() {}

    public Factura(String nombreMascota, String serviciosPrestados, String medicamentosAdministrados, double cargosAdicionales, double montoTotal) {
        this.nombreMascota = nombreMascota;
        this.serviciosPrestados = serviciosPrestados;
        this.medicamentosAdministrados = medicamentosAdministrados;
        this.cargosAdicionales = cargosAdicionales;
        this.montoTotal = montoTotal;
    }

    public String getNombreMascota() { return nombreMascota; }
    public void setNombreMascota(String nombreMascota) { this.nombreMascota = nombreMascota; }
    public String getServiciosPrestados() { return serviciosPrestados; }
    public void setServiciosPrestados(String serviciosPrestados) { this.serviciosPrestados = serviciosPrestados; }
    public String getMedicamentosAdministrados() { return medicamentosAdministrados; }
    public void setMedicamentosAdministrados(String medicamentosAdministrados) { this.medicamentosAdministrados = medicamentosAdministrados; }
    public double getCargosAdicionales() { return cargosAdicionales; }
    public void setCargosAdicionales(double cargosAdicionales) { this.cargosAdicionales = cargosAdicionales; }
    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }
}
