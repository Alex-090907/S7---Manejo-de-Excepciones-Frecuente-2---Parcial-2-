package ejercicio3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RegistroUsuario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exito = false;

        String nombre = null;
        int edad = -1;
        String correo = null;

        try {
            // --- Nombre ---
            boolean nombreValido = false;
            while (!nombreValido) {
                try {
                    System.out.print("Ingrese su nombre: ");
                    nombre = sc.nextLine();
                    if (nombre.trim().isEmpty()) {
                        throw new IllegalArgumentException("El nombre no puede estar vacío.");
                    }
                    nombreValido = true;
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage() + " Intente de nuevo.");
                }
            }

            // --- Edad ---
            boolean edadValida = false;
            while (!edadValida) {
                try {
                    System.out.print("Ingrese su edad: ");
                    edad = sc.nextInt();
                    sc.nextLine();
                    if (edad < 0 || edad > 120) {
                        throw new IllegalArgumentException("La edad debe estar entre 0 y 120 años.");
                    }
                    edadValida = true;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un número entero. Intente de nuevo.");
                    sc.nextLine(); // limpiar el buffer
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage() + " Intente de nuevo.");
                }
            }

            // --- Correo ---
            boolean correoValido = false;
            while (!correoValido) {
                try {
                    System.out.print("Ingrese su correo electrónico: ");
                    correo = sc.nextLine();
                    if (!correo.matches("^[^@]+@[^@]+\\.[a-zA-Z]{2,}$")) {
                        throw new EmailInvalidoException("El correo no tiene un formato válido.");
                    }
                    correoValido = true;
                } catch (EmailInvalidoException e) {
                    System.out.println("Error: " + e.getMessage() + " Intente de nuevo.");
                }
            }

            System.out.println("Usuario registrado: " + nombre + ", " + edad + " años, " + correo);
            exito = true;

        } finally {
            sc.close();
            System.out.println("Proceso de registro finalizado " + (exito ? "exitosamente." : "con errores."));
        }
    }
}