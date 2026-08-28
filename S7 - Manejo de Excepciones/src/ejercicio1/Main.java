package ejercicio1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();

        int a = 0;
        int b = 0;

        // --- Numerador ---
        boolean numeradorValido = false;
        while (!numeradorValido) {
            try {
                System.out.print("Ingrese el numerador: ");
                a = sc.nextInt();
                sc.nextLine();
                numeradorValido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero. Intente de nuevo.");
                sc.nextLine(); // limpiar el buffer
            }
        }

        // --- Denominador ---
        boolean denominadorValido = false;
        while (!denominadorValido) {
            try {
                System.out.print("Ingrese el denominador: ");
                b = sc.nextInt();
                sc.nextLine();
                denominadorValido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero. Intente de nuevo.");
                sc.nextLine(); // limpiar el buffer
            }
        }

        // --- División ---
        try {
            double resultado = calc.dividir(a, b);
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}