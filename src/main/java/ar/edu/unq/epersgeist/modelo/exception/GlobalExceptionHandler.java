package ar.edu.unq.epersgeist.modelo.exception;

import org.postgresql.util.PSQLException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EspirituIncompatibleConUbicacionException.class)
    public ResponseEntity<String> handleEspirituIncompatibleConUbicacion(EspirituIncompatibleConUbicacionException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EspirituNoEncontradoException.class)
    public ResponseEntity<String> handleEspirituNoEncontrado(EspirituNoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EspirituNoLibreException.class)
    public ResponseEntity<String> handleEspirituNoLibre(EspirituNoLibreException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EspirituYMediumEnDistintasUbicacionesException.class)
    public ResponseEntity<String> handleEspirituYMediumEnDistintasUbicaciones(EspirituYMediumEnDistintasUbicacionesException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ExorcistaSinAngelesException.class)
    public ResponseEntity<String> handleExorcistaSinAngeles(ExorcistaSinAngelesException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MediumConMuchoFlowException.class)
    public ResponseEntity<String> handleMediumConMuchoFlow(MediumConMuchoFlowException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MediumNoEncontradoException.class)
    public ResponseEntity<String> handleMediumNoEncontrado(MediumNoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MediumsEnDistintasUbicacionesException.class)
    public ResponseEntity<String> handleMediumsEnDistintasUbicaciones(MediumsEnDistintasUbicacionesException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NombreDeUbicacionRepetidoException.class)
    public ResponseEntity<String> handleNombreDeUbicacionRepetido(NombreDeUbicacionRepetidoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

        String errorMessages = fieldErrors.stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        return new ResponseEntity<>(errorMessages, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        return new ResponseEntity<>("Ups algo malio sal, verifique los datos e intente nuevamente", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return new ResponseEntity<>("La pagina seleccionada o el pageSize es invalido", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TipoEspirituInvalidoException.class)
    public ResponseEntity<String> TipoEspirituInvalido(TipoEspirituInvalidoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TipoUbicacionInvalidaException.class)
    public ResponseEntity<String> TipoUbicacionInvalida(TipoUbicacionInvalidaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UbicacionNoEncontradaException.class)
    public ResponseEntity<String> handleUbicacionNoEncontrada(UbicacionNoEncontradaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SantuarioCorruptoNoEncontradoException.class)
    public ResponseEntity<String> handleSantuarioCorruptoNoEncontrado(SantuarioCorruptoNoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EliminarUbicacionException.class)
    public ResponseEntity<String> EliminarUbicacion(EliminarUbicacionException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
