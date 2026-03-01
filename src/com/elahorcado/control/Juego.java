package com.elahorcado.control;

import static com.elahorcado.modelo.GlobalConfig.*;
import static com.elahorcado.control.CMD.*;
import com.elahorcado.vista.Animaciones;
import com.elahorcado.vista.Consola;
import java.util.ArrayList;
import java.util.Arrays;

public class Juego {

    public static void jugar(String categoriaSeleccionada, int indiceReal) {
        String nombreCategoria = ("ENCONTREMOS PALABRAS SOBRE " + categoriaSeleccionada);

        //Variables del juego
        int vidas = VIDAS;
        ArrayList<String> corazones = new ArrayList<>();
        
        Palabras.datosPalabra palabraElegida = Palabras.generarPalabra(indiceReal);
        String palabraOculta = palabraElegida.palabraNueva();
        String pista = palabraElegida.pistaPalabra();
        
        incognitas = palabraOculta.length();
        ArrayList<String> historialLetras = new ArrayList<>();
        char[] progreso = new char[palabraOculta.length()];

        Consola.limpiar();
        Consola.recuadro(1, 100, 1, 25, BLANCO);
        Consola.recuadro(2, 98, 2, 5, AMARILLO);
        Consola.encabezado(TITULOVENTANA, 3);
        Consola.encabezado(nombreCategoria, 4);

        //Logica principal para encontrar la palabra oculta
        for (int i = 0; i < palabraOculta.length(); i++) {
            progreso[i] = '_';
        }

        while (vidas > 0 && incognitas > 0) {
            corazones.clear();
            for(int i = 0; i < vidas; i++){
                corazones.add("❤️");
            }
            
            Consola.limpiarFila(7);
            Consola.imprimirTexto("Oportunidades restantes: " + String.join(" ", corazones), 7, 5);
            Consola.imprimirTexto("Letras por descubrir: " + AMARILLO + incognitas + RESET + "    ", 9, 5);
            Animaciones.dibujarMonito(vidas);

            String mjePista = (vidas < 3) ? "Pista: " + VERDE + pista + RESET : "Pista: ¡Aún no. Esfuerzate un poco!";
            Consola.imprimirTexto(mjePista, 22, 10);

            Consola.imprimirTexto(CYAN + Arrays.toString(progreso) + RESET, 14, Consola.centrarTexto(palabraOculta) - (palabraOculta.length()));

            String letra;
            while (true) {
                letra = CapturarLetra.leerLetra();

                //Validar que no hay un Enter vacio o con mas de una letra
                if (letra.length() != 1) {
                    Consola.limpiarFila(20);
                    Consola.imprimirTexto(AMARILLO + "¡Error! Ingresa solo UNA letra." + RESET, 20, 5);
                    esperar(1500);
                    Consola.limpiarFila(20);
                    continue;
                }

                // 2. Comprobar que la letra no se encuentra actualmente en el historial 
                if (historialLetras.contains(letra)) {
                    Consola.limpiarFila(20);
                    Consola.imprimirTexto(AMARILLO + "¡Ya usaste la letra " + letra + "! Intenta otra." + RESET, 20, 5);
                    esperar(1500); // Pausa breve para que el usuario lea el aviso
                    Consola.limpiarFila(20);
                    continue; // Vuelve a pedir la letra
                }

                //Si la letra ingresada es valida, se sale del bucle
                break;
            }

            //Añadir la letra al historial y buscar la letra dentro de la palabra
            historialLetras.add(letra);
            Boolean acierto = false;
            for (int i = 0; i < palabraOculta.length(); i++) {
                if (letra.charAt(0) == palabraOculta.charAt(i) && progreso[i] == '_') {
                    incognitas -= 1;
                    progreso[i] = letra.charAt(0);
                    acierto = true;
                }
            }

            if (!acierto) {
                vidas -= 1;
            }

            Consola.imprimirTexto("Letras utilizadas: " + historialLetras, 18, 5);

        }

        //Cargar animaciones dependiendo del resultado del juego
        if (incognitas == 0 && vidas > 0) {
            historialGlobal.add(palabraOculta);
            Animaciones.animacionVictoria(palabraOculta);
            ganados += 1;
        } else {
            Animaciones.animacionGameOver(palabraOculta);
            perdidos += 1;
        }

    }

}