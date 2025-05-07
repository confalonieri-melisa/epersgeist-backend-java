package ar.edu.unq.epersgeist.modelo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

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
}
