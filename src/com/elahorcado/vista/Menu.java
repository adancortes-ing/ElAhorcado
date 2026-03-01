package com.elahorcado.vista;

import static com.elahorcado.control.CMD.*;
import com.elahorcado.control.Juego;
import com.elahorcado.modelo.GlobalConfig;
import com.elahorcado.modelo.DataBase;
import java.util.Scanner;

public class Menu {

    private static int menuPosY;

    public static void dibujarMenu() {

        menuPosY = 7;

        Consola.limpiar();
        Consola.recuadro(2, 98, 2, 5, AMARILLO);
        Consola.encabezado(GlobalConfig.TITULO, 3);
        Consola.encabezado("ELIGE UNA CATEGORÍA PARA COMENZAR", 4);

        Consola.imprimirTexto("║ ESTADISTICAS", 7, 75);
        Consola.imprimirTexto("║", 8, 75);
        Consola.imprimirTexto("║ VICTORIAS: " + VERDE + GlobalConfig.ganados + RESET, 9, 75);
        Consola.imprimirTexto("║", 10, 75);
        Consola.imprimirTexto("║ DERROTAS: " + ROJO + GlobalConfig.perdidos + RESET, 11, 75);

        for (int i = 1; i <= DataBase.numCategorias(); i++) {
            Consola.imprimirTexto("( " + i + " )" + DataBase.catNombre(i - 1), menuPosY, 3);
            menuPosY++;
        }
        Consola.imprimirTexto("( " + (DataBase.numCategorias() + 1) + " ) SALIR DEL JUEGO", menuPosY + 1, 3);

        GlobalConfig.ALTURAMENU = menuPosY + 4;
        Consola.recuadro(1, 100, 1, GlobalConfig.ALTURAMENU, BLANCO);
        posicionXY(50, menuPosY + 2);

    }

    public static void elegirCategoria() throws Exception {
        Scanner captura = new Scanner(System.in);
        String entradaMenu = captura.nextLine().trim();
        int menuCategoria, indiceReal;

        try {
            if (entradaMenu.isEmpty()) {
                throw new Exception("Entrada vacia");
            }

            menuCategoria = Integer.parseInt(entradaMenu);
            indiceReal = menuCategoria - 1;

            if (indiceReal >= 0 && indiceReal < DataBase.numCategorias()) {
                GlobalConfig.menuValido = true;
                Juego.jugar(DataBase.catNombre(indiceReal), indiceReal);
            } else if (menuCategoria == DataBase.numCategorias() + 1) {
                salirSistema();
            } else {
                //Fuera de rango
                Consola.imprimirTexto(ROJO + "Opcion fuera de rango" + RESET, menuPosY + 3, 40);
                esperar(1000);
            }

        } catch (Exception e) {
            Consola.imprimirTexto(ROJO + "Entrada no válida, utilice solo números" + RESET, menuPosY + 3, 33);
            esperar(1000);
            menuCategoria = 0;
        }
    }

}
