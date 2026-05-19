package com.techlab.articulo.menu;

import java.util.Scanner;

public abstract class Menu {
    protected Scanner scanner;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public abstract void mostrarMenu();

    public abstract void ejecutar();

    protected int leerEntero(String mensaje) {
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

    protected double leerDouble(String mensaje) {
        System.out.println(mensaje);

        while (!scanner.hasNextDouble()) {
            System.out.println("ERROR: No ingresaste un número válido. Intente de nuevo.");
            scanner.nextLine();
            System.out.println(mensaje);
        }

        double numero = scanner.nextDouble();
        scanner.nextLine();

        return numero;
    }

    protected String leerTexto(String mensaje) {
        String texto = "";

        while (texto.isBlank()) {
            System.out.println(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isBlank()) {
                System.out.println("ERROR: No ingresaste un texto. Intente de nuevo.");
            }
        }

        return texto;
    }

    protected boolean leerSiNo(String mensaje) {
        String texto = "";

        do {
            System.out.println(mensaje + " (si/no)");
            texto = scanner.nextLine().trim();

            if (!texto.equalsIgnoreCase("si") && !texto.equalsIgnoreCase("no")) {
                System.out.println("ERROR: No ingresaste 'si' o 'no'. Intente de nuevo.");
            }
        } while (!texto.equalsIgnoreCase("si") && !texto.equalsIgnoreCase("no"));

        return texto.equalsIgnoreCase("si");
    }

}
