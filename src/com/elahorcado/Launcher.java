package com.elahorcado;

import java.io.IOException;

/**
 * Clase principal que abre la consola y comienza el juego.
 *
 * * @author Adán Cortes (CorLogic)
 * @version 1.0.0-stable
 */
public class Launcher {

    public static void main(String[] args) throws IOException {
        new ProcessBuilder("cmd", "/c", "title", "El Ahorcado v1.0-rc").inheritIO().start();

    }

}
