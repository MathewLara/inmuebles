package com.mathew.inmuebles;
/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Casa en Conjunto Cerrado.
 * Hereda de CasaUrbana.
 */
public class CasaConjuntoCerrado extends CasaUrbana {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 350;

    // Atributos específicos
    protected double valorAdministracion;
    protected boolean tienePiscina;
    protected boolean tieneCamposDeportivos;

    /*
     * Constructor de la clase CasaConjuntoCerrado.
     *
     * @param valorAdministracion Parametro que define el costo de administración.
     * @param tienePiscina Parametro booleano que indica si hay piscina.
     * @param tieneCamposDeportivos Parametro booleano que indica si hay campos deportivos.
     */
    public CasaConjuntoCerrado(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, double valorAdministracion, boolean tienePiscina, boolean tieneCamposDeportivos) {
        // Invoca al constructor de la clase padre (CasaUrbana)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del metodo imprimir para incluir los datos del conjunto cerrado.
     */
    @Override
    public void imprimir() {
        super.imprimir();
        System.out.println("Valor Administración: $" + valorAdministracion);
        System.out.println("Tiene Piscina: " + (tienePiscina ? "Sí" : "No"));
        System.out.println("Tiene Campos Deportivos: " + (tieneCamposDeportivos ? "Sí" : "No"));
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
