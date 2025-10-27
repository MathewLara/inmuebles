package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Casa Independiente.
 * Hereda de CasaUrbana.
 */
public class CasaIndependiente extends CasaUrbana {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 400;

    /*
     * Constructor de la clase CasaIndependiente.
     */
    public CasaIndependiente(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        // Invoca al constructor de la clase padre (CasaUrbana)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del metodo imprimir para incluir el precio de venta.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al metodo imprimir() de CasaUrbana
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
