package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.MediumBodyDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.MediumBodyUpdateDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.MediumResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.SimpleMediumResponseDTO;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/medium")
@CrossOrigin(origins = "http://localhost:5173")
public final class MediumControllerREST {
    private final MediumService mediumService;
    private final UbicacionService ubicacionService;

    public MediumControllerREST(MediumService mediumService, UbicacionService ubicacionService) {
        this.mediumService = mediumService;
        this.ubicacionService = ubicacionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MediumResponseDTO createMedium(@RequestBody @Valid MediumBodyDTO mediumDTO) {
        var ubicacion = ubicacionService.recuperar(mediumDTO.ubicacionID())
                .orElseThrow(UbicacionNoEncontradaException::new);
        var medium = mediumService.crear(mediumDTO.aModelo(ubicacion));

        return MediumResponseDTO.desdeModelo(medium);
    }

    @GetMapping("/{id}")
    public MediumResponseDTO getMediumById(@PathVariable Long id) {
        Medium medium = mediumService.recuperar(id)
                .orElseThrow(MediumNoEncontradoException::new);

        return MediumResponseDTO.desdeModelo(medium);
    }

    @GetMapping
    public List<SimpleMediumResponseDTO> getAllMediums() {
        return mediumService.recuperarTodos().stream()
                .map(SimpleMediumResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public void updateMedium(@PathVariable Long id, @RequestBody @Valid MediumBodyUpdateDTO mediumDTO) {
        var mediumExistente = mediumService.recuperar(id)
                .orElseThrow(MediumNoEncontradoException::new);
        var mediumActualizado = mediumDTO.aModelo(mediumExistente);
        mediumService.actualizar(mediumActualizado);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        var medium = mediumService.recuperar(id)
                .orElseThrow(MediumNoEncontradoException::new);
        mediumService.eliminar(medium);
    }

    @PutMapping("/{id}/descansar")
    public void descansarMedium(@PathVariable Long id) {
        mediumService.descansar(id);
    }

    @GetMapping("/{id}/espiritus")
    public List<EspirituResponseDTO> getEspiritusDeMedium(@PathVariable Long id) {
        var medium = mediumService.recuperar(id)
                .orElseThrow(MediumNoEncontradoException::new);

        return mediumService.espiritus(id)
                .stream()
                .map(EspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{idMedium}/invocar/{idEspiritu}")
    public EspirituResponseDTO invocarEspiritu(@PathVariable Long idMedium, @PathVariable Long idEspiritu) {
        var espirituInvocado = mediumService.invocar(idMedium, idEspiritu);
        return EspirituResponseDTO.desdeModelo(espirituInvocado);
    }

    @PutMapping("/{idMedium}/mover")
    public void moverMedium(@PathVariable Long idMedium, @RequestParam double latitud, @RequestParam double longitud) {
        mediumService.mover(idMedium, latitud, longitud);
    }

    @PutMapping("/{id1}/exorcizar/{id2}")
    public void exorcizar(@PathVariable Long id1, @PathVariable Long id2) {
        mediumService.exorcizar(id1, id2);
    }
}