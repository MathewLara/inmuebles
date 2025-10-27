package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Apartamento Familiar.
 * Hereda de Apartamento.
 * Paga un valor de administración.
 */
public class ApartamentoFamiliar extends Apartamento {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 300;

    // Atributo específico
    protected int valorAdministracion;

    /*
     * Constructor de la clase ApartamentoFamiliar.
     * @param valorAdministracion Parametro que define el costo de administración.
     */
    public ApartamentoFamiliar(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int valorAdministracion) {
        // Invoca al constructor de la clase padre (Apartamento)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.valorAdministracion = valorAdministracion;
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del metodo imprimir para incluir el valor de administración.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al método imprimir() de Apartamento
        System.out.println("Valor Administración: $" + valorAdministracion);
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
