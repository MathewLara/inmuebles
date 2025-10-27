package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Local Comercial.
 * Hereda de Local.
 */
public class LocalComercial extends Local {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 400;

    // Atributo específico
    protected String centroComercial;

    /*
     * Constructor de la clase LocalComercial
     * @param centroComercial Parametro que define el nombre del centro comercial.
     */
    public LocalComercial(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion, String centroComercial) {
        // Invoca al constructor de la clase padre (Local)
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.centroComercial = centroComercial;
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del mtodo imprimir para incluir el centro comercial.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al método imprimir() de Local
        System.out.println("Centro Comercial: " + centroComercial);
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}