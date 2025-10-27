package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Casa Rural.
 * Hereda de Casa.
 */
public class CasaRural extends Casa {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 200;

    // Atributos específicos de Casa Rural
    protected int distanciaCabera; // Distancia a la capital o cabecera municipal
    protected int altitud; // Altitud sobre el nivel del mar

    /*
     * Constructor de la clase CasaRural.
     * @param distanciaCabera Parametro que define la distancia a la capital.
     * @param altitud Parametro que define la altitud sobre el nivel del mar.
     */
    public CasaRural(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, int distanciaCabera, int altitud) {
        // Invoca al constructor de la clase padre (Casa)
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.distanciaCabera = distanciaCabera;
        this.altitud = altitud;
        // Calcula y asigna el precio de venta usando la constante
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del mwtodo imprimir para incluir los datos de la casa rural.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al metodo imprimir() de Casa
        System.out.println("Distancia a la capital (km): " + distanciaCabera);
        System.out.println("Altitud (msnm): " + altitud);
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
