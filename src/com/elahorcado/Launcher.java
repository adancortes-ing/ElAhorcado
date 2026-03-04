package com.elahorcado;

import com.elahorcado.control.CMD;
import com.elahorcado.control.Juego;
import com.elahorcado.vista.Menu;
import com.elahorcado.modelo.GlobalConfig;
import com.elahorcado.vista.Welcome;
import java.io.IOException;

/**
 * Clase principal que abre la consola y comienza el juego.
 *
 * * @author Adán Cortes (CorLogic)
 * @version 1.0.0-rc
 */
public class Launcher {

    public static void main(String[] args) throws IOException, Exception {
        new ProcessBuilder("cmd", "/c", "title", GlobalConfig.TITULO + GlobalConfig.VERSION).inheritIO().start();
        
        Welcome.loadScreen();
        
        do {
            Menu.dibujarMenu();
            Menu.datosCategoria categoriaElegida = Menu.elegirCategoria();

            if (GlobalConfig.menuValido == true) {
                Juego.jugar(categoriaElegida.nombre(), categoriaElegida.indice());
                GlobalConfig.menuValido = Menu.volverMenu();
            } else {
                continue;
            }
        } while (GlobalConfig.menuValido == false);

        CMD.salirSistema();

    }

}
