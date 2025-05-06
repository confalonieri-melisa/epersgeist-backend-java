package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.*;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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
    @ResponseStatus(HttpStatus.CREATED)
    public MediumResponseDTO createMedium(@RequestBody MediumBodyDTO mediumDTO) {
        var ubicacion = ubicacionService.recuperar(mediumDTO.ubicacionID())
                .orElseThrow(UbicacionNoEncontradaException::new);

        var medium = mediumService.crear(mediumDTO.aModelo(ubicacion));

        return MediumResponseDTO.desdeModelo(medium);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MediumResponseDTO> getMediumById(@PathVariable Long id) {
        Medium medium = mediumService.recuperar(id)
                .orElseThrow(MediumNoEncontradoException::new);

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
                .orElseThrow(MediumNoEncontradoException::new);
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
                .orElseThrow(MediumNoEncontradoException::new);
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