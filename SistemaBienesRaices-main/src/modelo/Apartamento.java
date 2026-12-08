/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

/**
 *
 * @author rocio
 */
public class Apartamento extends Propiedad {

    private int numeroHabitaciones;

    public Apartamento() {
        super();
    }

    public Apartamento(String codigo, String inquilino, String ubicacion,double precioAlquiler, String fechaContrato,
                       double cuotaMantenimiento, int numeroHabitaciones) {
        
        super(codigo, inquilino, ubicacion, precioAlquiler, fechaContrato, cuotaMantenimiento);
        setNumeroHabitaciones(numeroHabitaciones);
    }

    public int getNumeroHabitaciones() {
        return numeroHabitaciones;
    }

    public void setNumeroHabitaciones(int numeroHabitaciones) {
        if (numeroHabitaciones <= 0) {
            throw new IllegalArgumentException("El apartamento debe tener al menos una habitación.");
        }
        this.numeroHabitaciones = numeroHabitaciones;
    }

    @Override
    public String getTipoPropiedad() {
        return "Apartamento";
    }

    @Override
    public double calcularTotal() {
        return getPrecioAlquiler() + getCuotaMantenimiento();
    }
}
