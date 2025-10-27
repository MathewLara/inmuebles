package com.mathew.inmuebles;

/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase concreta para Oficina.
 * Hereda de Local.
 */
public class Oficina extends Local {

    // Constante estática para el valor por metro cuadrado
    private static final double VALOR_AREA = 450;

    // Atributo específico
    protected boolean esGobierno;

    /*
     * Constructor de la clase Oficina.
     * @param ... Parametros heredados
     * @param esGobierno Parametro booleano que indica si es del gobierno.
     */
    public Oficina(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion, boolean esGobierno) {
        // Invoca al constructor de la clase padre (Local)
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.esGobierno = esGobierno;
        // Calcula y asigna el precio de venta
        this.precioVenta = this.calcularPrecioVenta(VALOR_AREA);
    }

    /*
     * Sobrescritura del metodo imprimir para incluir si es del gobierno.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al método imprimir() de Local
        System.out.println("Es del gobierno: " + (esGobierno ? "Sí" : "No"));
        System.out.println("Precio de Venta: $" + precioVenta);
    }
}
