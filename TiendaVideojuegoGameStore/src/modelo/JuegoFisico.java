/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author abiga
 */

public class JuegoFisico extends VideoJuego {

    private double costoEnvio;

    public JuegoFisico(String titulo, String genero, double precioBase,boolean incluyeDLC, boolean esEdicionEspecial, double costoEnvio) {
        super(titulo, genero, precioBase, incluyeDLC, esEdicionEspecial);

        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcularPrecioFinal() {
    return super.calcularPrecioFinal() + this.costoEnvio;
    }

    @Override
    public String generarFicha() {
        String ficha = super.generarFicha();

        ficha += "\nFormato: FÍSICO\n";
        ficha += "Costo de envío: $" + String.format("%.2f", this.costoEnvio) + "\n";
        ficha += "TOTAL A PAGAR: $" + String.format("%.2f", this.calcularPrecioFinal());

        return ficha;
    }
}//Fin de class