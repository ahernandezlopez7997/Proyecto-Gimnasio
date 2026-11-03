package es.safareyes.gimnasio.validaciones;

import jakarta.validation.ConstraintValidator;

public class DniValidador implements ConstraintValidator<DniValido, String> {

    private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    @Override
    public boolean isValid(String dni, jakarta.validation.ConstraintValidatorContext context) {
//        Validar el formato del DNI: 8 dígitos seguidos de una letra
        if (dni == null || dni.isBlank()) {
            return true;
        }

        return dni.matches("\\d{8}[A-Za-z]");
    }
}
