package es.safareyes.gimnasio.validaciones;

import jakarta.validation.ConstraintValidator;

public class DniValidador implements ConstraintValidator<DniValido, String> {

    private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    @Override
    public boolean isValid(String dni, jakarta.validation.ConstraintValidatorContext context) {
//        Si el DNI es nulo o está vacío, se considera válido
//        (la obligatoriedad la comprueba @NotNull u otra restricción)
        if (dni == null || dni.isBlank()) {
            return true;
        }
        return esValido(dni);
    }

//    Validación estricta, reutilizable desde servicios (null/vacío NO es válido)
    public static boolean esValido(String dni) {
        if (dni == null || !dni.matches("\\d{8}[A-Za-z]")) {
            return false;
        }
//        Traemos el número del DNI y la letra estimada
        int numeroDni = Integer.parseInt(dni.substring(0,8));

//        La letra estimada se calcula tomando el resto de la división del número del DNI entre 23
        char letraEstimada = LETRAS_DNI.charAt(numeroDni % 23);

//        Comprobamos si la letra estimada coincide con la letra recibida
        char letraRecibida = Character.toUpperCase(dni.charAt(8));

//        Si es correcto, se considera válido
        return letraEstimada == letraRecibida;
    }
}
