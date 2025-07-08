package ar.edu.unq.epersgeist.controller.dto.realidad;

import ar.edu.unq.epersgeist.controller.dto.CorrupcionDTO;
import ar.edu.unq.epersgeist.modelo.Comparacion;

import java.util.List;

public record ComparacionDTO(String realidadIdA, CorrupcionDTO corrupcionA, List<SimpleEventoDTO> eventosA,
                             String realidadIdB, CorrupcionDTO corrupcionB, List<SimpleEventoDTO> eventosB,
                             String analisis) {

    public static ComparacionDTO desdeModelo(Comparacion comparacion) {
        return new ComparacionDTO(
                comparacion.getRealidadA().getId(),
                CorrupcionDTO.desdeModelo(comparacion.getCorrupcionA()),
                comparacion.getRealidadA().getEventos().stream()
                        .map(SimpleEventoDTO::desdeModelo)
                        .toList(),
                comparacion.getRealidadB().getId(),
                CorrupcionDTO.desdeModelo(comparacion.getCorrupcionB()),
                comparacion.getRealidadB().getEventos().stream()
                        .map(SimpleEventoDTO::desdeModelo)
                        .toList(),
                comparacion.getAnalisis()
        );
    }
}
