package com.elahorcado.vista;

import static com.elahorcado.control.CMD.*;
import com.elahorcado.control.CMD;
import com.elahorcado.modelo.GlobalConfig;

public class Welcome {

    public static void loadScreen() {
        int x = 35;
        double load = 0.0;

        // 1. Limpiar pantalla y dibujar Título Estático
        Consola.limpiar(); // Asumo que tienes un método para limpiar
        Consola.imprimirCen(AMARILLO + "  _______ _____ _______ ____  " + RESET, 4);
        Consola.imprimirCen(AMARILLO + " |__   __|_   _|__   __/ __ \\ " + RESET, 5);
        Consola.imprimirCen(AMARILLO + "    | |    | |    | | | |  | |" + RESET, 6);
        Consola.imprimirCen(AMARILLO + "    | |    | |    | | | |  | |" + RESET, 7);
        Consola.imprimirCen(AMARILLO + "    |_|   |_____|  |_|  \\____/ " + RESET, 8);
        Consola.imprimirCen(MAGENTA + "--- Edición de Consola " + GlobalConfig.VERSION + " ---" + RESET, 10);

        Consola.imprimirCen("Cargando base de datos de palabras...", 18);

        // 2. Ciclo de Carga con Animación
        for (int i = 0; i < 30; i++) {
            // Animación del Monito (Alterna cada 2 pasos de i)
            if (i % 2 == 0) {
                Consola.imprimirCen(VERDE + "  __ (o o) __  " + RESET, 13);
                Consola.imprimirCen(VERDE + "   \\__( - )__/  " + RESET, 14);
                Consola.imprimirCen(VERDE + "      _|_|_     " + RESET, 15);
            } else {
                Consola.imprimirCen(VERDE + "     (o o)     " + RESET, 13);
                Consola.imprimirCen(VERDE + "  /|__( - )__|\\ " + RESET, 14);
                Consola.imprimirCen(VERDE + "      _|_|_     " + RESET, 15);
            }

            // Tu barra de carga original
            Consola.imprimirTexto(CYAN + "█" + RESET, 21, x);

            // Ajuste de porcentaje para que llegue a 100 exacto
            int porcentaje = (i == 29) ? 100 : (int) Math.round(load);
            Consola.imprimirCen(porcentaje + " %", 20);

            load += 3.34;
            x++;
            CMD.esperar(150);
        }

        Consola.imprimirCen(VERDE + "!LISTO!" + RESET, 23);
        CMD.esperar(2000);
    }

}
