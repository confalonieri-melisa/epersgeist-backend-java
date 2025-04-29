package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.MediumBodyDTO;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/medium")
public final class MediumControllerREST {
    private final MediumService mediumService;
    private final UbicacionService ubicacionService;

    public MediumControllerREST(MediumService mediumService, UbicacionService ubicacionService) {
        this.mediumService = mediumService;
        this.ubicacionService = ubicacionService;
    }

    @PostMapping
    public Medium createMedium(@RequestBody MediumBodyDTO mediumDTO) {
        var ubicacion = ubicacionService.recuperar(mediumDTO.ubicacionID())
                .orElseThrow(() -> new NoSuchElementException("Ubicación no encontrada"));
        return mediumService.crear(mediumDTO.aModelo(ubicacion));
    }
}