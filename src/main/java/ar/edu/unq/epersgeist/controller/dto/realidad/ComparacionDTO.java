package ar.edu.unq.epersgeist.controller.dto.realidad;

import ar.edu.unq.epersgeist.controller.dto.CorrupcionDTO;

import java.util.List;

public record ComparacionDTO(String realidadIdA, CorrupcionDTO corrupcionA, List<SimpleEventoDTO> eventosA,
                             String realidadIdB, CorrupcionDTO corrupcionB, List<SimpleEventoDTO> eventosB,
                             String analisis) {

    public static ComparacionDTO desdeModelo(String realidadIdA, CorrupcionDTO corrupcionA, List<SimpleEventoDTO> eventosA,
                                              String realidadIdB, CorrupcionDTO corrupcionB, List<SimpleEventoDTO> eventosB,
                                              String analisis) {
        return new ComparacionDTO(
                realidadIdA,
                corrupcionA,
                eventosA,
                realidadIdB,
                corrupcionB,
                eventosB,
                analisis
        );
    }
}
