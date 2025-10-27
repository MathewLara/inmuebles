package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase abstracta para Casas.
 * Hereda de InmuebleVivienda.
 * Añade el atributo de número de pisos.
 */
public abstract class Casa extends InmuebleVivienda {

    // Atributo específico de una casa
    protected int numeroPisos;

    /*
     * Constructor de la clase Casa.
     * @param identificadorInmobiliario Parametro de la clase padre.
     * @param area Parametro de la clase padre.
     * @param direccion Parametro de la clase padre.
     * @param numeroHabitaciones Parametro de la clase padre.
     * @param numeroBanos Parametro de la clase padre.
     * @param numeroPisos Parametro que define el número de pisos de la casa.
     */
    public Casa(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        // Invoca al constructor de la clase padre (InmuebleVivienda)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.numeroPisos = numeroPisos;
    }

    /*
     * Sobrescritura del metodo imprimir para incluir el número de pisos.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al método imprimir() de InmuebleVivienda
        System.out.println("Número de Pisos: " + numeroPisos);
    }
}
