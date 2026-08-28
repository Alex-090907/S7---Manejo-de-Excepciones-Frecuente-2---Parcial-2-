# S7 - Manejo de Excepciones (Frecuente 2 - Parcial 2)

Programas en Java que implementan manejo de excepciones: excepciones estándar (`IllegalArgumentException`, `InputMismatchException`), excepciones personalizadas, múltiples bloques `catch` y bloques `finally`.

## Estructura del proyecto
```
src
├── ejercicio1
│ ├── Calculadora.java
│ └── Main.java
│
├── ejercicio2
│ ├── PasswordInvalidaException.java
│ ├── ValidadorPassword.java
│ └── TestValidadorPassword.java
│
└── ejercicio3
├── EmailInvalidoException.java
└── RegistroUsuario.java
```

## Ejercicio 1: Manejo de excepciones en operaciones matemáticas

Clase `Calculadora` con el método `dividir(int a, int b)`, que lanza `IllegalArgumentException` si el divisor es cero.

En `Main`, se solicitan el numerador y el denominador dentro de bucles `while` con reintento: si el usuario ingresa un valor no numérico, se captura `InputMismatchException`, se limpia el buffer del `Scanner` y se vuelve a pedir el dato. Al dividir, si el denominador es cero, se captura `IllegalArgumentException` y se muestra el mensaje de error.

**Excepciones manejadas:** `InputMismatchException`, `IllegalArgumentException`

## Ejercicio 2: Creación y uso de una excepción personalizada

Excepción personalizada `PasswordInvalidaException` (extiende `Exception`).

Clase `ValidadorPassword` con el método `validar(String password)`, que valida:
- Longitud mínima de 8 caracteres
- Al menos una letra mayúscula
- Al menos un número
- Al menos un carácter especial (validación adicional)

En `TestValidadorPassword`, se solicita la contraseña dentro de un bucle `while` con reintento: si no cumple algún criterio, se muestra el error específico y se vuelve a pedir hasta que sea válida.

**Excepciones manejadas:** `PasswordInvalidaException` (personalizada)

## Ejercicio 3: Uso de múltiples catch y finally

Excepción personalizada `EmailInvalidoException` (extiende `Exception`).

`RegistroUsuario` solicita nombre, edad y correo electrónico, cada uno en su propio bucle `while` con reintento:
- Nombre: no puede estar vacío (`IllegalArgumentException`)
- Edad: debe estar entre 0 y 120 años (`IllegalArgumentException`)
- Correo: debe cumplir un formato válido mediante expresión regular `^[^@]+@[^@]+\.[a-zA-Z]{2,}$` (`EmailInvalidoException`), en vez de solo verificar la presencia del símbolo `@`

Se usa un bloque `try` con múltiples `catch` y un bloque `finally` que imprime el resultado del proceso de registro, ejecutándose siempre, sin importar si hubo errores.

**Excepciones manejadas:** `IllegalArgumentException`, `EmailInvalidoException` (personalizada), `InputMismatchException`

## Mejoras agregadas sobre el enunciado base

- Reintento de datos en todos los campos de los tres ejercicios, en vez de terminar el programa al primer error
- Validación de carácter especial en la contraseña (Ejercicio 2)
- Validación de formato completo de correo con expresión regular, no solo presencia de `@` (Ejercicio 3)

## Ejecución

Cada ejercicio se ejecuta desde su clase con `main`:
- `ejercicio1.Main`
- `ejercicio2.TestValidadorPassword`
- `ejercicio3.RegistroUsuario`

## Video explicativo

https://youtu.be/qbye2xacoc0

## Autor

Alexis Vera — Ingeniería de Software, Universidad de los Andes (Uniandes)
