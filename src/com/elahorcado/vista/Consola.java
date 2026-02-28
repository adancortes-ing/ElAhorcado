package com.elahorcado.vista;

import static com.elahorcado.modelo.GlobalConfig.*;
import static com.elahorcado.control.CMD.*;
import java.io.IOException;

public class Consola {

    public static int centrarTexto(String texto) {
        int posX = ((COLS / 2) - (texto.length()) / 2);
        return posX;
    }

    public static void encabezado(String titulo, int posY) {
        posicionXY(centrarTexto(titulo), posY);
        System.out.println(titulo);
    }

    public static void imprimirCen(String texto, int posY) {
        posicionXY(centrarTexto(texto), posY);
        System.out.println(texto);
    }

    public static void imprimirTexto(String texto, int fila, int columna) {
        posicionXY(columna, fila);
        System.out.print(texto);
    }

    public static void limpiarFila(int linea) {
        posicionXY(2, linea);
        for (int i = 2; i < COLS; i++) {
            System.out.print(" ");
        }
    }

    public static void limpiar() {
        try {
            // Verifica si el usuario está en Windows
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Si es Linux o Mac, usa el comando de sus terminales
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (IOException | InterruptedException e) {
            // Si algo falla, al menos imprimimos espacios
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void recuadro(int supIzq, int supDer, int infIzq, int infDer, String color) {
        for (int i = supIzq; i <= supDer; i++) {
            posicionXY(i, supIzq);
            System.out.println(color + "━");
            posicionXY(i, infDer);
            System.out.println("━");
        }

        for (int i = supIzq; i <= infDer; i++) {
            posicionXY(supIzq, i);
            System.out.println(color + "┃");
            posicionXY(supDer, i);
            System.out.println("┃");

            posicionXY(supIzq, supIzq);
            System.out.println("┏");
            posicionXY(supDer, supIzq);
            System.out.println("┓");
            posicionXY(infIzq, infDer);
            System.out.println("┗");
            posicionXY(supDer, infDer);
            System.out.println("┛" + RESET);
        }
    }

}
