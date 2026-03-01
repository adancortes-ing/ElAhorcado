package com.elahorcado.control;

import com.elahorcado.modelo.DataBase;
import static com.elahorcado.modelo.GlobalConfig.*;
import java.util.concurrent.ThreadLocalRandom;

public class Palabras {

    public record datosPalabra(String palabraNueva, String pistaPalabra) {}

    public static datosPalabra generarPalabra(int indiceReal) {
        //Obtener categoria y generar palabra aleatoria
        int cantidadPalabras = DataBase.getTotalPalabras(indiceReal);
        String palabraGenerada, pistaGenerada;

        //Filtro para evitar generar palabras repetidas que ya han sido encontradas
        int intentosBusqueda = 0;

        do {

            int numAzar = ThreadLocalRandom.current().nextInt(0, cantidadPalabras);
            palabraGenerada = DataBase.getPalabra(indiceReal, numAzar);
            pistaGenerada = DataBase.getPista(indiceReal, numAzar);

            intentosBusqueda++;

            //Si se han jugado TODAS las palabras de la categoría, el historial se reinicia
            if (intentosBusqueda > cantidadPalabras * 2) {
                historialGlobal.clear();
            }

        } while (historialGlobal.contains(palabraGenerada));

        return new datosPalabra(palabraGenerada, pistaGenerada);
    }

}
