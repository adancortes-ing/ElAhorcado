package com.elahorcado.vista;

import static com.elahorcado.modelo.GlobalConfig.*;
import static com.elahorcado.vista.Consola.*;
import static com.elahorcado.control.CMD.*;

public class Animaciones {

    public static void dibujarMonito(int vidas) {
        // Usamos coordenadas fijas para que el monito aparezca siempre a la derecha
        int x = 80;
        int y = 7;

        posicionXY(x, y);
        System.out.print("  ╒════╗");
        posicionXY(x, y + 1);
        System.out.print("       ║");

        if (vidas <= 6) {
            posicionXY(x, y + 1);
            System.out.print("  |    ║");
        }

        // Cabeza
        posicionXY(x, y + 2);
        System.out.print(vidas <= 5 ? "  O    ║" : "       ║");

        // Cuerpo y brazos
        posicionXY(x, y + 3);
        if (vidas == 4) {
            System.out.print("  |    ║");
        } else if (vidas == 3) {
            System.out.print(" /|    ║");
        } else if (vidas <= 2) {
            System.out.print(" /|\\   ║");
        } else {
            System.out.print("       ║");
        }

        // Piernas
        posicionXY(x, y + 4);
        if (vidas == 1) {
            System.out.print(" /     ║");
        } else if (vidas <= 0) {
            System.out.print(" / \\   ║");
        } else {
            System.out.print("       ║");
        }

        posicionXY(x, y + 5);
        System.out.print("       ║");
        posicionXY(x, y + 6);
        System.out.print("═══════╩═");
    }

    public static void animacionGameOver(String palabraOculta) {
        limpiar();
        recuadro(1, 100, 1, 25, ROJO);

        // Coordenadas para el monito a la izquierda
        int mx = 10;
        int my = 9;

        String[] colores = {ROJO, AMARILLO, BLANCO};

        for (int i = 0; i < 6; i++) {
            String colorActual = colores[i % colores.length];

            // 1. Dibujamos al monito muerto (fijo)
            posicionXY(mx, my);
            System.out.print(ROJO + "  +--- +" + RESET);
            posicionXY(mx, my + 1);
            System.out.print(ROJO + "  |    |" + RESET);
            posicionXY(mx, my + 2);
            System.out.print(ROJO + "  X    |" + RESET); // Ojos de muerto
            posicionXY(mx, my + 3);
            System.out.print(ROJO + " /|\\   |" + RESET);
            posicionXY(mx, my + 4);
            System.out.print(ROJO + " / \\   |" + RESET);
            posicionXY(mx, my + 5);
            System.out.print(ROJO + "       |" + RESET);
            posicionXY(mx, my + 6);
            System.out.print(ROJO + "=========" + RESET);

            // 2. Mensaje GAME OVER parpadeante a la derecha del monito
            // Desplazamos el texto a la derecha (columna 30) para que no tape al mono
            posicionXY(30, 9 + (i % 2));
            System.out.print(colorActual + " GGGG   AAAA  M   M EEEEE     OOOO  V   V EEEEE RRRR  " + RESET);
            posicionXY(30, 10 + (i % 2));
            System.out.print(colorActual + "G      A    A MM MM E         O    O V   V E     R   R " + RESET);
            posicionXY(30, 11 + (i % 2));
            System.out.print(colorActual + "G  GG  AAAAAA M M M EEEE      O    O V   V EEEE  RRRR  " + RESET);
            posicionXY(30, 12 + (i % 2));
            System.out.print(colorActual + "G   G  A    A M   M E         O    O  V V  E     R  R  " + RESET);
            posicionXY(30, 13 + (i % 2));
            System.out.print(colorActual + " GGGG  A    A M   M EEEEE     OOOO   V   EEEEE R   R " + RESET);

            esperar(300);
        }

        if (incognitas < 3) {
            imprimirCen(BLANCO + "¡Estuviste tan cerca! La palabra era: " + CYAN + palabraOculta + RESET, 18);
        } else {
            imprimirCen(ROJO + "Tito murió sin saber la verdad... ¡Inténtalo de nuevo!" + RESET, 18);
        }
        imprimirCen("¿Quieres volver a jugar? S/N", 21);
    }

    public static void animacionVictoria(String palabraOculta) {
        limpiar();
        recuadro(1, 100, 1, 25, VERDE);

        String[] colores = {CYAN, VERDE, AMARILLO, BLANCO, MAGENTA};

        for (int i = 0; i < 10; i++) {
            String col = colores[i % colores.length];

            // 1. Dibujamos a TITO CELEBRANDO (Fuera de la horca)
            // Usamos \O/ para los brazos arriba
            posicionXY(45, 6);
            System.out.print(col + "     \\O/  " + RESET);
            posicionXY(45, 7);
            System.out.print(col + "      |   " + RESET);
            posicionXY(45, 8);
            System.out.print(col + "     / \\  " + RESET);

            posicionXY(38, 10);
            System.out.print(col + "¡GRACIAS, SALVASTE A TITO!" + RESET);

            // 2. Mensaje de la palabra
            imprimirCen(BLANCO + "La palabra era: " + VERDE + palabraOculta + RESET, 13);

            // 3. Efecto de confeti alrededor
            posicionXY(20 + (i * 3), 5);
            System.out.print(col + "." + RESET);
            posicionXY(80 - (i * 3), 15);
            System.out.print(col + "*" + RESET);
            posicionXY(10 + (i * 5), 20);
            System.out.print(col + "o" + RESET);

            esperar(200);
        }

        imprimirCen(BLANCO + "¿Quieres jugar de nuevo? S/N" + RESET, 18);
    }

}
