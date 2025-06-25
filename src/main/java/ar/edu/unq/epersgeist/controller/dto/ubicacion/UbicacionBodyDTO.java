package ar.edu.unq.epersgeist.controller.dto.ubicacion;

import ar.edu.unq.epersgeist.modelo.ubicacion.TipoUbicacion;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UbicacionBodyDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El flujo de energia no puede ser null") Integer flujoDeEnergia,
        @NotBlank(message = "El tipo no puede ser vacio") String tipo,
        @NotNull(message = "Las coordenadas no pueden ser vacias") List<CoordenadaDTO> coordenadas) {

    public Ubicacion aModelo() {
        TipoUbicacion tipoEnum = TipoUbicacion.desdeString(this.tipo);
        var coordenadas = this.coordenadas().stream().map(CoordenadaDTO::aModelo).toList();
        return tipoEnum.crear(this.nombre, this.flujoDeEnergia, coordenadas);
    }
}