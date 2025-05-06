package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.ReporteDTO;
import ar.edu.unq.epersgeist.servicios.EstadisticaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estadistica")
public final class EstadisticaControllerREST {
    private final EstadisticaService estadisticaService;

    public EstadisticaControllerREST(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @GetMapping("/santuarioCorrupto")
    public ReporteDTO getSantuarioCorrupto() {
        var reporte = estadisticaService.santuarioCorrupto();
        return ReporteDTO.desdeModelo(reporte);
    }
}
