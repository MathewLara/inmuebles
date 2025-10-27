package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Apartaestudio.
 * Hereda de Apartamento.
 * Tiene una sola habitación por definición.
 */
public class Apartaestudio extends Apartamento {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 200;

    /*
     * Constructor de la clase Apartaestudio.
     * @param ... (Parametros heredados)
     */
    public Apartaestudio(int identificadorInmobiliario, int area, String direccion, int numeroBanos) {
        // Invoca al constructor de la clase padre (Apartamento)
        // Se pasa '1' como número de habitaciones, según la definición del problema.
        super(identificadorInmobiliario, area, direccion, 1, numeroBanos);
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del metodo imprimir para incluir el precio de venta.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al metodo imprimir() de Apartamento
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
