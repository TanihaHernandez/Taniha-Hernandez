/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author abiga
 */


public class VideoJuego {

    protected String titulo;
    protected String genero;
    protected double precioBase;
    protected boolean incluyeDLC;
    protected boolean esEdicionEspecial;

    public VideoJuego(String titulo, String genero, double precioBase, boolean incluyeDLC, boolean esEdicionEspecial) {
        this.titulo = titulo;
        this.genero = genero;
        this.precioBase = precioBase;
        this.incluyeDLC = incluyeDLC;
        this.esEdicionEspecial = esEdicionEspecial;
    }// fin de cosntructor

    public double calcularPrecioFinal() {
        double total = this.precioBase;

        if (this.incluyeDLC) {
            total += 15.00;
        }

        if (this.esEdicionEspecial) {
            total += this.precioBase * 0.20;
        }

        return total;
    }

    public String generarFicha() {
        String ficha = " GAMESTORE \n";
        ficha += "Título: " + this.titulo + "\n";
        ficha += "Género: " + this.genero + "\n";
        ficha += "Precio base: $" + String.format("%.2f", this.precioBase) + "\n";
        ficha += "DLC: " + (this.incluyeDLC ? "Sí" : "No") + "\n";
        ficha += "Edición especial: " + (this.esEdicionEspecial ? "Sí" : "No") + "\n";

        return ficha;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getGenero() {
        return this.genero;
    }

    public double getPrecioBase() {
        return this.precioBase;
    }
}//Fin de class

    

