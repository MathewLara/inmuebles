package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase abstracta para Apartamentos.
 * Hereda de InmuebleVivienda.
 * Base para Apartaestudio y ApartamentoFamiliar.
 */
public abstract class Apartamento extends InmuebleVivienda {

    /*
     * Constructor de la clase Apartamento.
     * Simplemente pasa los parámetros al constructor de la clase padre (InmuebleVivienda).
     *
     */
    public Apartamento(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos) {
        // Invoca al constructor de la clase padre (InmuebleVivienda)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
    }

    // No necesita sobreescribir imprimir(), ya que no añade atributos nuevos.
    // Las clases hijas (Apartaestudio y Familiar) lo harán.
}
