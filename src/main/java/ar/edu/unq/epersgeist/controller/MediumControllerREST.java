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

    @PutMapping("/{id}/descansar")
    public void descansarMedium(@PathVariable Long id) {
        mediumService.descansar(id);
    }

    @PutMapping("/{idMedium}/invocar/{idEspiritu}")
    public ResponseEntity<EspirituResponseDTO> invocarEspiritu(@PathVariable Long idMedium, @PathVariable Long idEspiritu) {
        var espirituInvocado = mediumService.invocar(idMedium, idEspiritu);
        return ResponseEntity.ok(EspirituResponseDTO.desdeModelo(espirituInvocado));
    }
}