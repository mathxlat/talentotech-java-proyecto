package com.techlab.articulo.menu;

import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;
import com.techlab.articulo.utils.Secuencias;
import com.techlab.articulo.utils.Validaciones;

public class MenuCategorias extends Menu {
    private Repositorio<Articulo> repositorioArticulos;
    private Repositorio<Categoria> repositorioCategorias;

    public MenuCategorias(Scanner scanner, Repositorio<Articulo> repositorioArticulos,
            Repositorio<Categoria> repositorioCategorias) {
        super(scanner);
        this.repositorioArticulos = repositorioArticulos;
        this.repositorioCategorias = repositorioCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n===== MENÚ CATEGORÍAS =====");
        System.out.println("1 -  Ingresar categoría");
        System.out.println("2 -  Listar categorías");
        System.out.println("3 -  Consultar categoría");
        System.out.println("4 -  Modificar categoría");
        System.out.println("5 -  Eliminar categoría");
        System.out.println("0 -  Volver");
    }

    @Override
    public void ejecutar() {
        int opcion = -1;
        do {
            mostrarMenu();
            opcion = leerEntero("Ingrese una opción:");
            switch (opcion) {
                case 1:
                    ingresarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    consultarCategoria();
                    break;
                case 4:
                    modificarCategoria();
                    break;
                case 5:
                    eliminarCategoria();
                    break;
                case 0:
                    System.out.println("Volviendo al inicio...");
                    break;

                default:
                    System.out.println("Ingresaste una opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);
    }

    private void ingresarCategoria() {
        System.out.println("\n===== INGRESAR CATEGORÍA =====");

        String nombre = pedirNombreCategoria(-1);
        String descripcion = pedirDescripcionCategoria();

        Categoria nuevaCategoria = new Categoria(Secuencias.generarCodigoCategoria(), nombre, descripcion);

        repositorioCategorias.agregar(nuevaCategoria);

        System.out.println("Categoría ingresada correctamente.");
    }

    private void listarCategorias() {
        System.out.println("\n===== LISTA CATEGORÍAS =====");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("Sin categorías disponibles para listar.");
            return;
        }

        repositorioCategorias.listar()
                .stream()
                .forEach(categoria -> System.out.println(categoria.toString()));
    }

    private void consultarCategoria() {
        System.out.println("\n===== CONSULTAR CATEGORÍA =====");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("Sin categorías disponibles para consular.");
            return;
        }

        int codigo = leerEntero("Ingrese código de la categoría:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría:");
        }

        Categoria categoria = repositorioCategorias.buscarPorCodigo(codigo);

        while (categoria == null) {
            System.out.println("Ingresaste categoría inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría:");
            categoria = repositorioCategorias.buscarPorCodigo(codigo);
        }

        System.out.println(categoria.toString());
    }

    private void modificarCategoria() {
        System.out.println("\n===== MODIFICAR CATEGORÍA =====");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("Sin categorías disponibles para modificar.");
            return;
        }

        int codigo = leerEntero("Ingrese código de la categoría:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría:");
        }

        Categoria categoria = repositorioCategorias.buscarPorCodigo(codigo);

        while (categoria == null) {
            System.out.println("Ingresaste categoría inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría:");
            categoria = repositorioCategorias.buscarPorCodigo(codigo);
        }

        System.out.println(categoria.toString());

        String nombre = pedirNombreCategoria(categoria.getCodigo());
        String descripcion = pedirDescripcionCategoria();

        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);

        System.out.println("Categoría modificada correctamente.");
    }

    private void eliminarCategoria() {
        System.out.println("\n===== ELIMINAR CATEGORÍA =====");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("Sin categorías disponibles para eliminar.");
            return;
        }

        int codigo = leerEntero("Ingrese código de la categoría:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría");
        }

        Categoria categoria = repositorioCategorias.buscarPorCodigo(codigo);

        while (categoria == null) {
            System.out.println("Ingresaste categoría inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría:");
            categoria = repositorioCategorias.buscarPorCodigo(codigo);
        }

        if (categoriaTieneArticulosAsociados(categoria)) {
            System.out.println("Categoría tiene artículos asociados.");
            return;
        }

        repositorioCategorias.eliminar(categoria);
        System.out.println("Categoría eliminada correctamente.");
    }

    private String pedirNombreCategoria(int codigoExcluir) {
        String nombre = leerTexto("Ingrese nombre de la categoría:");

        while (existeNombreCategoria(nombre, codigoExcluir)) {
            System.out.println("Ingresaste nombre de categoría ya existente. Intente de nuevo.");
            nombre = leerTexto("Ingrese nombre de la categoría:");
        }

        return nombre;
    }

    private String pedirDescripcionCategoria() {
        return leerTexto("Ingrese descripción de la categoría:");
    }

    private boolean existeNombreCategoria(String nombre, int codigoExcluir) {
        for (Categoria categoria : repositorioCategorias.listar()) {
            if (categoria.getNombre().equalsIgnoreCase(nombre)
                    && categoria.getCodigo() != codigoExcluir) {
                return true;
            }
        }

        return false;
    }

    private boolean categoriaTieneArticulosAsociados(Categoria categoria) {
        for (Articulo articulo : repositorioArticulos.listar()) {
            if (articulo.getCategoria().equals(categoria)) {
                return true;
            }
        }

        return false;
    }

}
