package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.TipoUbicacion;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UbicacionBodyDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El flujo de energia no puede ser null") Integer flujoDeEnergia,
        @NotBlank(message = "El tipo no puede ser vacio") String tipo) {

    public Ubicacion aModelo() {
        TipoUbicacion tipoEnum = TipoUbicacion.desdeString(this.tipo);
        return tipoEnum.crear(this.nombre, this.flujoDeEnergia);
    }
}