package es.safareyes.gimnasio.excepciones;

public class DniNoValidoException extends RuntimeException {
    public DniNoValidoException(String message) {
        super(message);
    }
}
