package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.ReporteDTO;
import ar.edu.unq.epersgeist.controller.dto.snapshot.SnapshotResponseDTO;
import ar.edu.unq.epersgeist.servicios.EstadisticaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/estadistica")
@CrossOrigin(origins = "http://localhost:5173")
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

    @PostMapping("/snapshot")
    public void createSnapshot() {
        estadisticaService.crearSnapshot();
    }

    @GetMapping("/snapshot")
    public SnapshotResponseDTO getSnapshot(@RequestParam ("fecha") @DateTimeFormat(pattern = "yyyy.MM.dd") LocalDate fecha) {
        var snapshot = estadisticaService.obtenerSnapshot(fecha);
        return SnapshotResponseDTO.desdeModelo(snapshot);
    }
}