package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase base abstracta que modela un Inmueble.
 * Sirve como plantilla para que otras clases hereden sus características comunes.
 * No puede ser instanciada directamente.
 */
public abstract class Inmueble {

    // Atributos protegidos para que sean accesibles por las clases hijas
    protected int identificadorInmobiliario;
    protected int area; // En metros cuadrados
    protected String direccion;
    protected double precioVenta; // Este valor se calculará en las subclases

    /*
     * Constructor de la clase Inmueble.
     * @param identificadorInmobiliario Parametro que define el Identificador único del inmueble.
     * @param area Parametro que define el Área en metros cuadrados del inmueble.
     * @param direccion Parametro que define la Dirección del inmueble.
     */
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    /*
     * Metodo que calcula el precio de venta basado en el área.
     * El 'valorPorMetroCuadrado' es provisto por cada subclase concreta.
     * @param valorPorMetroCuadrado El valor monetario por metro cuadrado.
     * @return El precio de venta total calculado.
     */
    public double calcularPrecioVenta(double valorPorMetroCuadrado) {
        // La subclase llamará a este metodo y guardará el resultado en 'precioVenta'
        return this.area * valorPorMetroCuadrado;
    }

    /*
     * Metodo que imprime los datos básicos del inmueble.
     * Las subclases deben llamar a este metodo (usando super.imprimir())
     * y luego imprimir sus propios atributos.
     */
    public void imprimir() {
        System.out.println("Identificador Inmobiliario: " + identificadorInmobiliario);
        System.out.println("Área (m²): " + area);
        System.out.println("Dirección: " + direccion);
        // Nota: El precioVenta se imprime en la subclase,
        // ya que solo allí se calcula y asigna.
    }
}
