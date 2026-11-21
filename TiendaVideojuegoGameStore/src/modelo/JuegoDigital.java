/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author abiga
 */

public class JuegoDigital extends VideoJuego {

    private double porcentajeDescuento;
    private String codigoActivacion;

    public JuegoDigital(String titulo, String genero, double precioBase,boolean incluyeDLC, boolean esEdicionEspecial,  double porcentajeDescuento) {

        super(titulo, genero, precioBase, incluyeDLC, esEdicionEspecial);

        this.porcentajeDescuento = porcentajeDescuento;

        int numero = (int) (Math.random() * 9000) + 1000;

        this.codigoActivacion = "GS-" + numero + "-DIG";
    }

    @Override
    public double calcularPrecioFinal() {
        double subtotal = super.calcularPrecioFinal();
        double descuento = subtotal * this.porcentajeDescuento;
        
        return subtotal - descuento;
    }

    @Override
    public String generarFicha() {
        String ficha = super.generarFicha();
        ficha += "\nFormato: DIGITAL\n";
        ficha += "Descuento: " + (this.porcentajeDescuento * 100) + "%\n";
        ficha += "Código de activación: " + this.codigoActivacion + "\n";
        ficha += "TOTAL A PAGAR: $" + String.format("%.2f", this.calcularPrecioFinal());

        return ficha;
    }
}