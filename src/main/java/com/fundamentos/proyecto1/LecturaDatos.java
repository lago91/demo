package com.fundamentos.proyecto1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LecturaDatos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese Entero: ");
            int entero = scanner.nextInt();

            System.out.print("Ingrese numero decimal: ");
            double puntoDecimal = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Ingrese nombre: ");
            String nombre = scanner.nextLine();

            //Char
            System.out.print("Ingrese caracter: ");
            String caracter = scanner.nextLine();
            char caracterCast = caracter.charAt(0);

            System.out.println("Entero: " + entero);
            System.out.println("Doble: " + puntoDecimal);
            System.out.println("Nombre: " + nombre);
            System.out.println("Caracter: " + caracterCast);

        } catch (InputMismatchException e) {
            System.out.println("Tipo incorrecto" + e);
        } finally {
            scanner.close();
        }
    }

}
