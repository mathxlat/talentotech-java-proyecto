package com.techlab.articulo.repository;

import java.util.ArrayList;
import java.util.List;

import com.techlab.articulo.interfaces.Identificable;

public class Repositorio<T extends Identificable> {
    private ArrayList<T> lista;

    public Repositorio() {
        lista = new ArrayList<>();
    }

    public boolean agregar(T objeto) {
        return lista.add(objeto);
    }

    public List<T> listar() {
        return new ArrayList<>(lista);
    }

    public T buscarPorCodigo(int codigo) {
        return lista.stream()
                .filter(objeto -> objeto.getCodigo() == codigo)
                .findFirst()
                .orElse(null);
    }

    public boolean eliminar(T objeto) {
        return lista.remove(objeto);
    }

    public boolean estaVacio() {
        return lista.isEmpty();
    }

    public int cantidad() {
        return lista.size();
    }

}
