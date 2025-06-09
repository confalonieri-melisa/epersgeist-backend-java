package ar.edu.unq.epersgeist.controller.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AreaDTO(
        @NotNull(message = "Los vertices no pueden ser null")
        // @Size(min = 3) si no se cumple tira ConstraintViolationException; si queremos usar CoordenadasInsuficientesException tiene que ser en el mapper
        List<@Valid CoordenadaDTO> vertices
) {}
