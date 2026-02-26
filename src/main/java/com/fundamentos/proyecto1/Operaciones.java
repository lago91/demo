package com.fundamentos.proyecto1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Operaciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ingrese el primer numero: ");
            int numero1 = scanner.nextInt();
            System.out.println("Ingrese el segundo numero: ");
            int numero2 = scanner.nextInt();
            int suma = numero1 + numero2;

            System.out.println("Resultado de la suma: " + suma);

        } catch (InputMismatchException e) {
            System.out.println("Tipo incorrecto" + e);
        } finally {
            scanner.close();
        }
    }

}
