package com.elahorcado;

import com.elahorcado.vista.Menu;
import com.elahorcado.modelo.GlobalConfig;
import java.io.IOException;

/**
 * Clase principal que abre la consola y comienza el juego.
 *
 * * @author Adán Cortes (CorLogic)
 * @version 1.0.0-stable
 */
public class Launcher {

    public static void main(String[] args) throws IOException, Exception {
        new ProcessBuilder("cmd", "/c", "title", "El Ahorcado v1.0.0-stable").inheritIO().start();

        do{
        Menu.dibujarMenu();
        Menu.elegirCategoria();
        } while(!GlobalConfig.menuValido);

    }

}
