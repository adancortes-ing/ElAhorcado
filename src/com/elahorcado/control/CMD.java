package com.elahorcado.control;

import static com.elahorcado.modelo.GlobalConfig.*;
import static com.elahorcado.vista.Consola.*;
import java.io.IOException;

public class CMD {

    // Colores para la consola
    public static final String RESET = "\u001B[0m";
    public static final String NEGRO = "\u001B[30m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    public static void configurar() {
        try {
            String comando = String.format("mode con cols=%d lines=%d", COLS, LINES);
            new ProcessBuilder("cmd", "/c", comando).inheritIO().start().waitFor();
        } catch (IOException | InterruptedException e) {
        }
    }

    public static void posicionXY(int x, int y) {
        // El código ANSI es: \033[ (fila) ; (columna) H
        // Importante: En ANSI las coordenadas suelen empezar en 1,1
        System.out.printf("\033[%d;%dH", y, x);
    }

    public static void esperar(int tiempo) {
        try {
            Thread.sleep(tiempo); // 1000ms = 1 segundo
        } catch (InterruptedException e) {
            // Esto es necesario por si algo interrumpe el sueño del programa
            Thread.currentThread().interrupt();
        }
    }

    public static void salirSistema() {
        imprimirCen("Saliendo...", LINES - 2);
        esperar(1500);
        try {
            // Ejecutamos el comando taskkill sobre la propia consola
            // /F es forzado, /IM es por nombre de imagen, /T cierra procesos hijos
            new ProcessBuilder("cmd", "/c", "taskkill /F /IM cmd.exe /T").start();

            // Inmediatamente después cerramos Java
            System.exit(0);
        } catch (IOException e) {
            System.exit(0); // Si falla el comando, al menos cerramos Java
        }
    }

}
