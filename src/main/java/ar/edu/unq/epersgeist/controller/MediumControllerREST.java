package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.MediumBodyDTO;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/medium")
public final class MediumControllerREST {
    private final MediumService mediumService;
    private final UbicacionService ubicacionService;
    private final EspirituService espirituService;


    public MediumControllerREST(MediumService mediumService, UbicacionService ubicacionService, EspirituService espirituService) {
        this.mediumService = mediumService;
        this.ubicacionService = ubicacionService;
        this.espirituService = espirituService;
    }

    @PostMapping
    public Medium createMedium(@RequestBody MediumBodyDTO mediumDTO) {
        var ubicacion = ubicacionService.recuperar(mediumDTO.ubicacionID())
                .orElseThrow(() -> new NoSuchElementException("Ubicación no encontrada"));
        return mediumService.crear(mediumDTO.aModelo(ubicacion));
    }

    @PutMapping("/{idMedium}/invocar/{idEspiritu}")
    public ResponseEntity<EspirituResponseDTO> invocarEspiritu(@PathVariable Long idMedium, @PathVariable Long idEspiritu) {
        var espirituInvocado = mediumService.invocar(idMedium, idEspiritu);
        return ResponseEntity.ok(EspirituResponseDTO.desdeModelo(espirituInvocado));
    }
}