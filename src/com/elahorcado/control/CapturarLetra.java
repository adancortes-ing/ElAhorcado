package com.elahorcado.control;

import static com.elahorcado.vista.Consola.*;
import static com.elahorcado.control.CMD.*;

import java.util.Scanner;

public class CapturarLetra {

    public static String leerLetra() {
        Scanner sc = new Scanner(System.in);
        String entrada = "";

        while (true) {
            limpiarFila(16);
            imprimirTexto("Ingresa una letra: ", 16, 5);
            entrada = sc.nextLine().trim(); // .trim() quita espacios accidentales

            if (entrada.isEmpty() || !Character.isLetter(entrada.charAt(0))) {
                limpiarFila(20);
                imprimirTexto(AMARILLO + "¡Debes ingresar una letra!" + RESET, 20, 5);
                esperar(1500);
                limpiarFila(20);
                continue; // Regresa al inicio del bucle
            }

            // Si llegamos aquí, es porque escribió algo
            String letra = entrada.toUpperCase();
            return letra;
        }
    }

}
