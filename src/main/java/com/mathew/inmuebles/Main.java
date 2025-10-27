package com.mathew.inmuebles;
/*
 * author: Mathew Lara
 * fecha y version: 26/10/2025 version: 1.0
 * descripcion: Clase principal del proyecto Inmuebles.
 * Se crea una lista de 7 propiedades, se muestran sus datos
 * y se calcula el valor total.
 */
public class Main {

    /*
     * Metodo principal que se ejecuta al iniciar el programa.
     * @param args Argumentos de línea de comandos (no se usan).
     */
    public static void main(String[] args) {
        System.out.println("#############################################");
        System.out.println("   INVENTARIO DE PROPIEDADES DISPONIBLES");
        System.out.println("#############################################");

        Inmueble[] propiedades = new Inmueble[7];

        //Casa en Conjunto
        propiedades[0] = new CasaConjuntoCerrado(301, 110,
                "Residencial El Trébol, Casa 12",
                3, 3, 2, 180000.0, true, false); // Con piscina, sin campos

        //Oficina
        propiedades[1] = new Oficina(901, 45, "WorkPlaza, Oficina 305",
                TipoLocal.INTERNO, true); // Es del gobierno

        //Apartamento Familiar
        propiedades[2] = new ApartamentoFamiliar(101, 75,
                "Torres del Río, Apto 802",
                2, 2, 130000); // 2 hab, 2 baños, admin

        //Casa Independiente
        propiedades[3] = new CasaIndependiente(401, 190,
                "Calle Los Robles 10-45",
                4, 3, 1); // 4 hab, 3 baños, 1 piso
        //CasaRural
        propiedades[4] = new CasaRural(501, 250,
                "Finca La Esmeralda",
                5, 3, 2, 30, 2100); // 5 hab, 3 baños, 2 pisos, 30km, 2100m

        // partaestudio
        propiedades[5] = new Apartaestudio(102, 38,
                "Edificio El Loft, #505",
                1); // 1 baño

        // LocalComercial
        propiedades[6] = new LocalComercial(601, 80,
                "Plaza Central, Local 12",
                TipoLocal.CALLE, // Da a la calle
                "Plaza Central");

        System.out.println("\n--- INICIO DEL REPORTE DE PROPIEDADES ---");

        double contadorTotal = 0.0; // Variable con nombre diferente

        // Usamos un bucle for tradicional (con 'i')
        for (int i = 0; i < propiedades.length; i++) {

            // Imprimimos un separador simple
            System.out.println("\n########## Propiedad ID: " + propiedades[i].identificadorInmobiliario + " ##########");

            //Java llama al 'imprimir()' correcto
            propiedades[i].imprimir();

            // Sumamos el precio de esta propiedad al total
            contadorTotal = contadorTotal + propiedades[i].precioVenta;
        }

        System.out.println("\n\n#############################################");
        System.out.println("   CÁLCULO TOTAL DEL INVENTARIO");
        System.out.println("#############################################");
        System.out.println("El valor total de las " + propiedades.length + " propiedades es: $" + contadorTotal);
        System.out.println("#############################################");
    }
}