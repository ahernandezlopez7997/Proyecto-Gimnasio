package es.safareyes.gimnasio.excepciones;

/**
 * Hereda de ElementoNoEncontrado para que GlobalErrorController la convierta en 404.
 */
public class RecursoNoEncontradoException extends ElementoNoEncontrado {
    public RecursoNoEncontradoException(String message) {
        super(message);
    }
}
