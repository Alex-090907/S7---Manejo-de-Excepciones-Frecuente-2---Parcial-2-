package ejercicio2;

public class ValidadorPassword {
    public void validar(String password) throws PasswordInvalidaException {
        if (password.length() < 8) {
            throw new PasswordInvalidaException("La contraseña debe tener mínimo 8 caracteres.");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new PasswordInvalidaException("La contraseña debe tener al menos una letra mayúscula.");
        }
        if (!password.matches(".*[0-9].*")) {
            throw new PasswordInvalidaException("La contraseña debe tener al menos un número.");
        }
        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
            throw new PasswordInvalidaException("La contraseña debe tener al menos un carácter especial.");
        }
        System.out.println("Contraseña válida.");
    }
}