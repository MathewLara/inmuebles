package com.mathew.inmuebles;

/*
 * author: Mathewe LARA
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase abstracta para Locales.
 * Hereda de Inmueble.
 */
public abstract class Local extends Inmueble {

    // Atributo específico que usa la enumeración TipoLocal
    protected TipoLocal localizacion;

    /*
     * Constructor de la clase Local.
     * @param localizacion Parametro que define si es INTERNO o CALLE.
     */
    public Local(int identificadorInmobiliario, int area, String direccion, TipoLocal localizacion) {
        // Invoca al constructor de la clase padre (Inmueble)
        super(identificadorInmobiliario, area, direccion);
        this.localizacion = localizacion;
    }

    /*
     * Sobrescritura del mwtodo imprimir para incluir la localización.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Llama al metodo imprimir() de Inmueble
        System.out.println("Localización: " + localizacion);
    }
}