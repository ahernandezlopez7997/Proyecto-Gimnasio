package es.safareyes.gimnasio.excepciones;

public class RelacionNoEncontrada extends RuntimeException {
    public RelacionNoEncontrada(String message) {
        super(message);
    }
}
