package ar.edu.unq.epersgeist.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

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
                .collect(Collectors.joining("; "));

        return new ResponseEntity<>(errorMessages, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String error = "Ups algo malio sal, no se pudo procesar la solicitud. Verifique los datos ingresados.";
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({IllegalArgumentException.class, MissingServletRequestParameterException.class})
    public ResponseEntity<String> handleIllegalArgumentOrMissingParam() {
        String error = "Ups algo malio sal, los datos son incorrectos. Verifique e intente nuevamente";
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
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

    @ExceptionHandler(PaginacionInvalidaException.class)
    public ResponseEntity<String> handlePaginacionInvalida(PaginacionInvalidaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UmbralDeEnergiaNoPermitidoException.class)
    public ResponseEntity<String> handleUmbralDeEnergiaNoPermitido(UmbralDeEnergiaNoPermitidoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MismoIdException.class)
    public ResponseEntity<String> handleMismoId(MismoIdException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UbicacionLejanaException.class)
    public ResponseEntity<String> handleUbicacionLejana(UbicacionLejanaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UbicacionesNoConectadasException.class)
    public ResponseEntity<String> handleUbicacionesNoConectadas(UbicacionesNoConectadasException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DominarRecursivoException.class)
    public ResponseEntity<String> handleDominarRecursivo(DominarRecursivoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CoordenadaFueraDeUbicacionException.class)
    public ResponseEntity<String> handleCoordenadaFueraDeUbicacion(CoordenadaFueraDeUbicacionException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CoordenadasInsuficientesException.class)
    public ResponseEntity<String> handleCoordenadasInsuficientes(CoordenadasInsuficientesException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EspirituMuyLejanoException.class)
    public ResponseEntity<String> handleEspirituMuyLejano(EspirituMuyLejanoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EspirituFueraDeRangoException.class)
    public ResponseEntity<String> handleEspirituFueraDeRango(EspirituFueraDeRangoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SnapshotNoEncontradoException.class)
    public ResponseEntity<String> handleSnapshotNoEncontrado(SnapshotNoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RealidadNoEncontradaException.class)
    public ResponseEntity<String> handleRealidadNoEncontrada(RealidadNoEncontradaException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EventoNoEncontradoException.class)
    public ResponseEntity<String> handleEventoNoEncontrado(EventoNoEncontradoException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoExisteEstadoPrevioException.class)
    public ResponseEntity<String> handleNoExisteEstadoPrevio(NoExisteEstadoPrevioException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}