/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author rocio
 */
public class Mantenimiento {

    private String codigo;
    private String codigoPropiedad;
    private double costoMantenimiento;
    private LocalDate fechaInicial;
    private LocalDate fechaFinal;
    private LocalDate proximoMantenimiento;
    private String observaciones;

    public Mantenimiento() {
    }

    public Mantenimiento(String codigo, String codigoPropiedad, double costoMantenimiento,String fechaInicial, String fechaFinal,String proximoMantenimiento, String observaciones) {
        this.codigo = codigo;
        this.codigoPropiedad = codigoPropiedad;
        this.costoMantenimiento = costoMantenimiento;
        setFechaInicial(fechaInicial);
        setFechaFinal(fechaFinal);
        setProximoMantenimiento(proximoMantenimiento);
        this.observaciones = observaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoPropiedad() {
        return codigoPropiedad;
    }

    public void setCodigoPropiedad(String codigoPropiedad) {
        this.codigoPropiedad = codigoPropiedad;
    }

    public double getCostoMantenimiento() {
        return costoMantenimiento;
    }

    public void setCostoMantenimiento(double costoMantenimiento) {
        this.costoMantenimiento = costoMantenimiento;
    }

    public LocalDate getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = Propiedad.validarFecha(fechaInicial);
    }

    public LocalDate getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(String fechaFinal) {
        LocalDate fecha = Propiedad.validarFecha(fechaFinal);
        if (this.fechaInicial != null && fecha.isBefore(this.fechaInicial)) {
            throw new IllegalArgumentException("La fecha final no puede ser menor que la fecha inicial.");
        }
        this.fechaFinal = fecha;
    }

    public LocalDate getProximoMantenimiento() {
        return proximoMantenimiento;
    }

    public void setProximoMantenimiento(String proximoMantenimiento) {
        this.proximoMantenimiento = Propiedad.validarFecha(proximoMantenimiento);
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}//fin de Mantenimiento