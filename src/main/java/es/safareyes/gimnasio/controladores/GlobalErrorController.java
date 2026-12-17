package es.safareyes.gimnasio.controladores;

import es.safareyes.gimnasio.excepciones.DniNoValidoException;
import es.safareyes.gimnasio.excepciones.ElementoDuplicado;
import es.safareyes.gimnasio.excepciones.ElementoNoEncontrado;
import es.safareyes.gimnasio.excepciones.RNException;
import es.safareyes.gimnasio.excepciones.RelacionNoEncontrada;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalErrorController {

//    Metodo para manejar errores de reglas de negocio
    @ExceptionHandler(RNException.class)
    public ProblemDetail reglaNegocio(RNException e){
//        Si no quieres que sea un error 404, puedes cambiar el status HttpStatus.valueOf(409) por ejemplo
        return construir(HttpStatus.valueOf(422), "Regla de negocio no cumplida",
                e.getMessage());
    }

//    Metodo para manejar errores de duplicados
    @ExceptionHandler(ElementoDuplicado.class)
    public ProblemDetail elementoDuplicado(ElementoDuplicado e){
        return construir(HttpStatus.valueOf(409), "Elemento duplicado",
                e.getMessage());
    }


//    Metodo para manejar errores de ausencia de elementos
    @ExceptionHandler(ElementoNoEncontrado.class)
    public ProblemDetail ElementoNoEncontrado(ElementoNoEncontrado e) {
        return construir(HttpStatus.NOT_FOUND, "Elemento no encontrado",
                e.getMessage());
    }

//    Metodo para manejar errores de ausencia de relaciones
    @ExceptionHandler(RelacionNoEncontrada.class)
    public ProblemDetail RelacionNoEncontrada(RelacionNoEncontrada e) {
        return construir(HttpStatus.NOT_FOUND, "Relacion no encontrada",
                e.getMessage());
    }

//    Metodo para manejar errores de validacion de los dtos
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail validacion(MethodArgumentNotValidException e) {
        Map<String, String> errores = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));

        ProblemDetail problema = construir(HttpStatus.BAD_REQUEST,
                "Datos no válidos", "Revisa los campos indicados");
        problema.setProperty("errores", errores);
        return problema;
    }

//    Metodo para manejar DNI no validos en servicios de integracion
    @ExceptionHandler(DniNoValidoException.class)
    public ProblemDetail dniNoValido(DniNoValidoException e) {
        return construir(HttpStatus.BAD_REQUEST, "DNI no válido", e.getMessage());
    }

    //    Metodo generico de errores
    private ProblemDetail construir(HttpStatus estado, String titulo, String detalle) {
        ProblemDetail problema = ProblemDetail.forStatusAndDetail(estado, detalle);
        problema.setTitle(titulo);
        problema.setProperty("timestamp", LocalDateTime.now());
        return problema;
    }
}
