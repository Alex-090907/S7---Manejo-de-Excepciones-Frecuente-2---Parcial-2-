package ejercicio2;

import java.util.Scanner;

public class TestValidadorPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ValidadorPassword validador = new ValidadorPassword();

        boolean passwordValida = false;
        while (!passwordValida) {
            try {
                System.out.print("Ingrese su contraseña: ");
                String password = sc.nextLine();
                validador.validar(password);
                passwordValida = true;
            } catch (PasswordInvalidaException e) {
                System.out.println("Error: " + e.getMessage() + " Intente de nuevo.");
            }
        }

        sc.close();
        System.out.println("Registro de contraseña finalizado.");
    }
}