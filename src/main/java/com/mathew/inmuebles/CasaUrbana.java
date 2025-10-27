package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase abstracta para Casa Urbana.
 * Hereda de Casa.
 * Es la base para CasaConjuntoCerrado y CasaIndependiente.
 */
public abstract class CasaUrbana extends Casa {

    /*
     * Constructor de la clase CasaUrbana.
     * Simplemente pasa los parámetros al constructor de la clase padre (Casa).
     */
    public CasaUrbana(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        // Invoca al constructor de la clase padre (Casa)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
    }

    // No necesita sobreescribir imprimir(), ya que no añade atributos nuevos.
    // Las clases hijas (ConjuntoCerrado e Independiente) lo harán.
}