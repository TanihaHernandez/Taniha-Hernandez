/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

/**
 *
 * @author rocio
 */
public class LocalComercial extends Propiedad {

    private double metrosCuadrados;
    private double recargoComercial;

    public LocalComercial() {
        super();
    }

    public LocalComercial(String codigo, String inquilino, String ubicacion,
                          double precioAlquiler, String fechaContrato,
                          double cuotaMantenimiento, double metrosCuadrados,
                          double recargoComercial) {
      
        super(codigo, inquilino, ubicacion, precioAlquiler, fechaContrato, cuotaMantenimiento);
        setMetrosCuadrados(metrosCuadrados);
        setRecargoComercial(recargoComercial);
    }

    public double getMetrosCuadrados() {
        return metrosCuadrados;
    }

    public void setMetrosCuadrados(double metrosCuadrados) {
        if (metrosCuadrados <= 0) {
            throw new IllegalArgumentException("Los metros cuadrados deben ser mayores que cero.");
        }
        this.metrosCuadrados = metrosCuadrados;
    }

    public double getRecargoComercial() {
        return recargoComercial;
    }

    public void setRecargoComercial(double recargoComercial) {
        if (recargoComercial < 0) {
            throw new IllegalArgumentException("El recargo comercial no puede ser negativo.");
        }
        this.recargoComercial = recargoComercial;
    }

    @Override
    public String getTipoPropiedad() {
        return "Local Comercial";
    }

    @Override
    public double calcularTotal() {
        double montoRecargo = getPrecioAlquiler() * (recargoComercial / 100.0);
        return getPrecioAlquiler() + getCuotaMantenimiento() + montoRecargo;
    }
}//fin de LocalComercial
