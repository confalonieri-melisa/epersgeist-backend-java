package ar.edu.unq.epersgeist.controller.dto.realidad;

import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.persistencia.dto.EspirituRavenDTO;

import java.util.List;
import java.util.stream.Collectors;

public record RealidadParalelaDTO(String id, String nombre, List<EventoDTO> eventos, List<EspirituRavenDTO> espiritus) {

    public static RealidadParalelaDTO desdeModelo(RealidadParalela realidad) {
        return new RealidadParalelaDTO(
                realidad.getId(),
                realidad.getNombre(),
                realidad.getEventos().stream().map(EventoDTO::desdeModelo).collect(Collectors.toList()),
                realidad.getEspiritus()
        );
    }
}
