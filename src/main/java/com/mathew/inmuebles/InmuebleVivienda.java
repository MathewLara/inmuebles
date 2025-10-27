package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase abstracta para inmuebles destinados a vivienda.
 * Hereda de Inmueble y añade atributos comunes de vivienda.
 */
public abstract class InmuebleVivienda extends Inmueble {

    // Atributos específicos de viviendas
    protected int numeroHabitaciones;
    protected int numeroBanos;

    /*
     * Constructor de la clase InmuebleVivienda.
     * @param identificadorInmobiliario Parametro de la clase padre Inmueble.
     * @param area Parametro de la clase padre Inmueble.
     * @param direccion Parametro de la clase padre Inmueble.
     * @param numeroHabitaciones Parametro que define el número de habitaciones.
     * @param numeroBanos Parametro que define el número de baños.
     */
    public InmuebleVivienda(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos) {
        // Invoca al constructor de la clase padre (Inmueble)
        super(identificadorInmobiliario, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }

    /*
     * Sobrescritura del mrtodo imprimir para incluir los datos de la vivienda.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al metodo imprimir() de Inmueble
        System.out.println("Número de Habitaciones: " + numeroHabitaciones);
        System.out.println("Número de Baños: " + numeroBanos);
    }
}