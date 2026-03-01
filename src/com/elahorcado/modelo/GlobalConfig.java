package com.elahorcado.modelo;

public class GlobalConfig {

    public static final int COLS = 100;
    public static final int LINES = 25;
    public static int ALTURAMENU;
    public static boolean menuValido = false;

    public static final String TITULO = "* * SALVA A TITO EL MONITO * *";
    public static final int VIDAS = 7;
    public static int ganados, perdidos, incognitas;
    
    public static String palabraOculta;
    public static String pista;

    public static java.util.HashSet<String> historialGlobal = new java.util.HashSet<>();

}
