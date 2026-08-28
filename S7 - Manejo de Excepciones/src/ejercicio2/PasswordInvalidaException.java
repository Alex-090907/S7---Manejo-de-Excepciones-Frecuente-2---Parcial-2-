package ejercicio2;

public class PasswordInvalidaException extends Exception {
    public PasswordInvalidaException(String mensaje) {
        super(mensaje);
    }
}