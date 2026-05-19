package com.techlab.articulo;

import java.util.Scanner;

import com.techlab.articulo.menu.MenuArticulos;
import com.techlab.articulo.menu.MenuCategorias;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Iniciando programa...");

        Scanner scanner = new Scanner(System.in);
        Repositorio<Articulo> repositorioArticulos = new Repositorio<>();
        Repositorio<Categoria> repositorioCategorias = new Repositorio<>();

        MenuArticulos menuArticulos = new MenuArticulos(scanner, repositorioArticulos, repositorioCategorias);
        MenuCategorias menuCategorias = new MenuCategorias(scanner, repositorioArticulos, repositorioCategorias);

        int opcion = -1;
        do {
            System.out.println("******************************");
            System.out.println("**         PROGRAMA         **");
            System.out.println("**  ARTÍCULOS Y CATEGORÍAS  **");
            System.out.println("******************************");
            System.out.println("1 -  Menú artículos");
            System.out.println("2 -  Menú categorías");
            System.out.println("0 -  Salir");

            opcion = leerEntero(scanner, "Ingrese una opción:");

            switch (opcion) {
                case 1:
                    menuArticulos.ejecutar();
                    break;
                case 2:
                    menuCategorias.ejecutar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Ingresaste una opción inválida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();

        System.out.println("Programa finalizado.");
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.println(mensaje);

        while (!scanner.hasNextInt()) {
            System.out.println("ERROR: No ingresaste un número entero válido. Intente de nuevo.");
            scanner.nextLine();
            System.out.println(mensaje);
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }
}
