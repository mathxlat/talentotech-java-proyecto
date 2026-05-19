package com.techlab.articulo.menu;

import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;
import com.techlab.articulo.utils.Secuencias;
import com.techlab.articulo.utils.Validaciones;

public class MenuArticulos extends Menu {
    private Repositorio<Articulo> repositorioArticulos;
    private Repositorio<Categoria> repositorioCategorias;

    public MenuArticulos(Scanner scanner, Repositorio<Articulo> repositorioArticulos,
            Repositorio<Categoria> repositorioCategorias) {
        super(scanner);
        this.repositorioArticulos = repositorioArticulos;
        this.repositorioCategorias = repositorioCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n===== MENÚ ARTÍCULOS =====");
        System.out.println("1 -  Ingresar artículo");
        System.out.println("2 -  Listar artículos");
        System.out.println("3 -  Consultar artículo");
        System.out.println("4 -  Modificar artículo");
        System.out.println("5 -  Eliminar artículo");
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
                    ingresarArticulo();
                    break;
                case 2:
                    listarArticulos();
                    break;
                case 3:
                    consultarArticulo();
                    break;
                case 4:
                    modificarArticulo();
                    break;
                case 5:
                    eliminarArticulo();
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

    private void ingresarArticulo() {
        System.out.println("\n===== INGRESAR ARTÍCULO =====");

        if (repositorioCategorias.estaVacio()) {
            System.out.println("Sin categorías disponibles.");
            return;
        }

        int tipo = -1;
        boolean opcionValida = false;

        do {
            System.out.println("-- Tipos de artículo --");
            System.out.println("0 -> Electrónico");
            System.out.println("1 -> Alimenticio");
            tipo = leerEntero("Ingrese tipo de artículo:");

            if (tipo == 0 || tipo == 1) {
                opcionValida = true;
            } else {
                System.out.println("Ingresaste tipo de artículo inexistente. Intente de nuevo.");
            }
        } while (!opcionValida);

        Articulo nuevoArticulo;
        String nombre = pedirNombreArticulo();
        double precio = pedirPrecioArticulo();
        Categoria categoria = pedirCategoriaExistente();

        while (existeArticuloDuplicado(nombre, categoria, -1)) {
            System.out.println("Ingresaste artículo ya existente. Intente de nuevo.");
            nombre = pedirNombreArticulo();
            categoria = pedirCategoriaExistente();
        }

        if (tipo == 0) {
            int garantiaMeses = pedirGarantia();
            nuevoArticulo = new ArticuloElectronico(Secuencias.generarCodigoArticulo(), nombre, precio,
                    categoria, garantiaMeses);
        } else {
            int diasParaVencimiento = pedirDiasParaVencimiento();
            nuevoArticulo = new ArticuloAlimenticio(Secuencias.generarCodigoArticulo(), nombre, precio,
                    categoria, diasParaVencimiento);
        }

        repositorioArticulos.agregar(nuevoArticulo);

        System.out.println("Artículo ingresado correctamente.");
    }

    private void listarArticulos() {
        System.out.println("\n===== LISTA ARTÍCULOS =====");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Sin artículos disponibles para listar.");
            return;
        }

        repositorioArticulos.listar()
                .stream()
                .forEach(articulo -> System.out.println(articulo.toString()));
    }

    private void consultarArticulo() {
        System.out.println("\n===== CONSULTAR ARTÍCULO =====");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Sin artículos disponibles para consular.");
            return;
        }

        int codigo = leerEntero("Ingrese código del artículo:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
        }

        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        while (articulo == null) {
            System.out.println("Ingresaste artículo inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
            articulo = repositorioArticulos.buscarPorCodigo(codigo);
        }

        System.out.println(articulo.toString());
    }

    private void modificarArticulo() {
        System.out.println("\n===== MODIFICAR ARTÍCULO =====");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Sin artículos disponibles para modificar.");
            return;
        }

        int codigo = leerEntero("Ingrese código del artículo:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
        }

        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        while (articulo == null) {
            System.out.println("Ingresaste artículo inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
            articulo = repositorioArticulos.buscarPorCodigo(codigo);
        }

        System.out.println(articulo.toString());

        int tipo = -1;
        boolean opcionValida = false;

        do {
            System.out.println("-- Tipos de artículo --");
            System.out.println("0 -> Electrónico");
            System.out.println("1 -> Alimenticio");
            tipo = leerEntero("Ingrese tipo de artículo:");

            if (tipo == 0 || tipo == 1) {
                opcionValida = true;
            } else {
                System.out.println("Ingresaste tipo de artículo inexistente. Intente de nuevo.");
            }
        } while (!opcionValida);

        Articulo nuevoArticulo;
        String nombre = pedirNombreArticulo();
        double precio = pedirPrecioArticulo();
        Categoria categoria = pedirCategoriaExistente();

        while (existeArticuloDuplicado(nombre, categoria, articulo.getCodigo())) {
            System.out.println("Ingresaste artículo ya existente. Intente de nuevo.");
            nombre = pedirNombreArticulo();
            categoria = pedirCategoriaExistente();
        }

        if (tipo == 0) {
            int garantiaMeses = pedirGarantia();
            nuevoArticulo = new ArticuloElectronico(articulo.getCodigo(), nombre, precio,
                    categoria, garantiaMeses);
        } else {
            int diasParaVencimiento = pedirDiasParaVencimiento();
            nuevoArticulo = new ArticuloAlimenticio(articulo.getCodigo(), nombre, precio,
                    categoria, diasParaVencimiento);
        }

        repositorioArticulos.agregar(nuevoArticulo);
        repositorioArticulos.eliminar(articulo);

        System.out.println("Artículo modificado correctamente.");
    }

    private void eliminarArticulo() {
        System.out.println("\n===== ELIMINAR ARTÍCULO =====");

        if (repositorioArticulos.estaVacio()) {
            System.out.println("Sin artículos disponibles para eliminar.");
            return;
        }

        int codigo = leerEntero("Ingrese código del artículo:");

        while (!Validaciones.validarNoNegativo(codigo)) {
            System.out.println("Ingresaste código negativo. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
        }

        Articulo articulo = repositorioArticulos.buscarPorCodigo(codigo);

        while (articulo == null) {
            System.out.println("Ingresaste artículo inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código del artículo:");
            articulo = repositorioArticulos.buscarPorCodigo(codigo);
        }

        repositorioArticulos.eliminar(articulo);
        System.out.println("Artículo eliminado correctamente.");
    }

    private String pedirNombreArticulo() {
        return leerTexto("Ingrese nombre del artículo:");
    }

    private double pedirPrecioArticulo() {
        double precio = leerDouble("Ingrese precio del artículo:");

        while (!Validaciones.validarNoNegativo(precio)) {
            System.out.println("Ingresaste precio negativo. Intente de nuevo.");
            precio = leerDouble("Ingrese precio del artículo:");
        }

        return precio;
    }

    private int pedirGarantia() {
        int garantia = leerEntero("Ingrese garantía del artículo:");

        while (!Validaciones.validarNoNegativo(garantia)) {
            System.out.println("Ingresaste garantía negativa. Intente de nuevo.");
            garantia = leerEntero("Ingrese garantía del artículo:");
        }

        return garantia;
    }

    private int pedirDiasParaVencimiento() {
        int diasParaVencimiento = leerEntero("Ingrese días para vencimiento del artículo:");

        while (!Validaciones.validarNoNegativo(diasParaVencimiento)) {
            System.out.println("Ingresaste días para vencimiento negativos. Intente de nuevo.");
            diasParaVencimiento = leerEntero("Ingrese días para vencimiento del artículo:");
        }

        return diasParaVencimiento;
    }

    private Categoria pedirCategoriaExistente() {
        int codigo = leerEntero("Ingrese código de la categoría del artículo:");

        Categoria categoria = repositorioCategorias.buscarPorCodigo(codigo);

        while (categoria == null) {
            System.out.println("Ingresaste categoría inexistente. Intente de nuevo.");
            codigo = leerEntero("Ingrese código de la categoría del artículo:");
            categoria = repositorioCategorias.buscarPorCodigo(codigo);
        }

        return categoria;
    }

    private boolean existeArticuloDuplicado(String nombre, Categoria categoria, int codigoExcluir) {
        for (Articulo articulo : repositorioArticulos.listar()) {
            if (articulo.getNombre().equalsIgnoreCase(nombre)
                    && articulo.getCategoria().equals(categoria)
                    && articulo.getCodigo() != codigoExcluir) {
                return true;
            }
        }

        return false;
    }

}
