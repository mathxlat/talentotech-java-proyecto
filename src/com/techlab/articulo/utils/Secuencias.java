package com.techlab.articulo.utils;

public final class Secuencias {
    private static int proximoCodigoArticulo;
    private static int proximoCodigoCategoria;

    private Secuencias() {
        proximoCodigoArticulo = 0;
        proximoCodigoCategoria = 0;
    }

    public static int generarCodigoArticulo() {
        return proximoCodigoArticulo++;
    }

    public static int generarCodigoCategoria() {
        return proximoCodigoCategoria++;
    }
}
