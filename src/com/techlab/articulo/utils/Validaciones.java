package com.techlab.articulo.utils;

public final class Validaciones {

    private Validaciones() {
    }

    public static boolean validarTextoNoVacio(String texto) {
        return !texto.isBlank();
    }

    public static boolean validarLongitudMaxima(String texto, int maximo) {
        return texto.length() <= maximo;
    }

    public static boolean validarNoNegativo(int valor) {
        return valor >= 0;
    }

    public static boolean validarNoNegativo(double valor) {
        return valor >= 0;
    }
}
