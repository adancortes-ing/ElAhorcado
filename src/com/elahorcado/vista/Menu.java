package com.elahorcado.vista;

import static com.elahorcado.control.CMD.*;
import com.elahorcado.modelo.GlobalConfig;
import com.elahorcado.modelo.DataBase;
import java.util.Scanner;

public class Menu {

    private static int menuPosY;
    private static final Scanner captura = new Scanner(System.in);

    public static void dibujarMenu() {
        int alturaMenu;
        menuPosY = 7;

        Consola.limpiar();
        Consola.recuadro(2, 98, 2, 5, AMARILLO);
        Consola.encabezado(GlobalConfig.TITULOVENTANA, 3);
        Consola.encabezado("ELIGE UNA CATEGORÍA PARA COMENZAR", 4);

        Consola.imprimirTexto("║ ESTADISTICAS", 7, 75);
        Consola.imprimirTexto("║", 8, 75);
        Consola.imprimirTexto("║ VICTORIAS: " + VERDE + GlobalConfig.ganados + RESET, 9, 75);
        Consola.imprimirTexto("║", 10, 75);
        Consola.imprimirTexto("║ DERROTAS: " + ROJO + GlobalConfig.perdidos + RESET, 11, 75);

        for (int i = 1; i <= DataBase.numCategorias(); i++) {
            Consola.imprimirTexto("( " + i + " ) " + DataBase.catNombre(i - 1), menuPosY, 3);
            menuPosY++;
        }
        Consola.imprimirTexto("( " + (DataBase.numCategorias() + 1) + " ) SALIR DEL JUEGO", menuPosY + 1, 3);

        alturaMenu = menuPosY + 4;
        Consola.recuadro(1, 100, 1, alturaMenu, BLANCO);
        posicionXY(50, menuPosY + 2);

    }

    public record datosCategoria(String nombre, int indice) {

    }

    public static datosCategoria elegirCategoria() throws Exception {

        String nombreCat = "";
        String entradaMenu = captura.nextLine().trim();
        int menuCategoria, indiceReal, idx = 0;

        try {
            if (entradaMenu.isEmpty()) {
                throw new Exception("Entrada vacia");
            }

            menuCategoria = Integer.parseInt(entradaMenu);
            indiceReal = menuCategoria - 1;

            if (indiceReal >= 0 && indiceReal < DataBase.numCategorias()) {
                GlobalConfig.menuValido = true;
                nombreCat = DataBase.catNombre(indiceReal);
                idx = indiceReal;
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
        }

        return new datosCategoria(nombreCat, idx);
    }

    public static boolean volverMenu() {
        String entrada;
        char respuesta;
        boolean salir = false;

        do {
            int fila = (GlobalConfig.incognitas == 0) ? 19 : 22;
            Consola.limpiarFila(fila);
            posicionXY(GlobalConfig.COLS / 2, fila);
            entrada = captura.nextLine().trim().toUpperCase();

            //Si la entrada esta vacía o el primer caracter no es S o N, se reinicia el bucle
            if (entrada.isEmpty() || entrada.charAt(0) != 'S' && entrada.charAt(0) != 'N') {
                continue;
            }

            respuesta = entrada.charAt(0);
            break;

        } while (true);
        
        if (respuesta == 'S') {
            salir = false;
        } else {
            salir = true;
        }

        return salir;
    }
}
