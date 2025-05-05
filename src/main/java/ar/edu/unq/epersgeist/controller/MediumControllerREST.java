package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.MediumBodyDTO;
import ar.edu.unq.epersgeist.controller.dto.MediumBodyUpdateDTO;
import ar.edu.unq.epersgeist.controller.dto.MediumResponseDTO;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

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

    @GetMapping("/{id}")
    public ResponseEntity<MediumResponseDTO> getMediumById(@PathVariable Long id) {
        Medium medium = mediumService.recuperar(id)
                .orElseThrow(() -> new NoSuchElementException("Medium no encontrado"));

        return ResponseEntity.ok(MediumResponseDTO.desdeModelo(medium));
    }

    @GetMapping
    public List<MediumResponseDTO> getAllMediums() {
        return mediumService.recuperarTodos().stream()
                .map(MediumResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public void updateMedium(@PathVariable Long id, @RequestBody MediumBodyUpdateDTO mediumDTO) {
        var mediumExistente = mediumService.recuperar(id)
                .orElseThrow(() -> new NoSuchElementException("Medium no encontrado"));
        var mediumActualizado = mediumDTO.aModelo(mediumExistente);
        mediumService.actualizar(mediumActualizado);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        mediumService.eliminar(mediumService.recuperar(id).get());
    }

    @PutMapping("/{id}/descansar")
    public void descansarMedium(@PathVariable Long id) {
        mediumService.descansar(id);
    }

    @GetMapping("/{id}/espiritus")
    public ResponseEntity<List<EspirituResponseDTO>> getEspiritusDeMedium(@PathVariable Long id) {
        var medium = mediumService.recuperar(id)
                .orElseThrow(() -> new NoSuchElementException("Medium no encontrado"));
        var espiritus = mediumService.espiritus(id)
                .stream()
                .map(EspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
        return ResponseEntity.ok(espiritus);
    }

    @PutMapping("/{idMedium}/invocar/{idEspiritu}")
    public ResponseEntity<EspirituResponseDTO> invocarEspiritu(@PathVariable Long idMedium, @PathVariable Long idEspiritu) {
        var espirituInvocado = mediumService.invocar(idMedium, idEspiritu);
        return ResponseEntity.ok(EspirituResponseDTO.desdeModelo(espirituInvocado));
    }

    @PutMapping("/{idMedium}/mover/{idUbicacion}")
    public void moverMedium(@PathVariable Long idMedium, @PathVariable Long idUbicacion) {
        mediumService.mover(idMedium, idUbicacion);
    }

    @PutMapping("/{id1}/exorcizar/{id2}")
    public void exorcizar(@PathVariable Long id1, @PathVariable Long id2) {
        mediumService.exorcizar(id1, id2);
    }
}