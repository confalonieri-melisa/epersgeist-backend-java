package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.*;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.modelo.exception.UbicacionNoEncontrada;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ubicacion")

public final class UbicacionControllerREST {
    private final UbicacionService ubicacionService;

    public UbicacionControllerREST(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UbicacionResponseDTO createUbicacion(@RequestBody UbicacionBodyDTO ubicacionDTO) {
        var ubicacion = ubicacionService.crear(ubicacionDTO.aModelo());
        return UbicacionResponseDTO.desdeModelo(ubicacion);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UbicacionResponseDTO> getUbicacionById(@PathVariable Long id) {
        Ubicacion ubicacion = ubicacionService.recuperar(id)
                .orElseThrow(UbicacionNoEncontrada::new);

        return ResponseEntity.ok(UbicacionResponseDTO.desdeModelo(ubicacion));
    }

    @GetMapping
    public List<UbicacionResponseDTO> getAllUbicaciones() {
        return ubicacionService.recuperarTodos().stream()
                .map(UbicacionResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ubicacionService.eliminar(ubicacionService.recuperar(id).get());
    }

    @PutMapping("/{id}")
    public void updateUbicacion(@PathVariable Long id, @RequestBody UbicacionBodyUpdateDTO ubicacionDTO) {
        var ubicacionExistente = ubicacionService.recuperar(id)
                .orElseThrow(UbicacionNoEncontrada::new);
        var ubicacionActualizada = ubicacionDTO.aModelo(ubicacionExistente);
        ubicacionService.actualizar(ubicacionActualizada);
    }

    @GetMapping("/{id}/espiritus")
    public List<EspirituResponseDTO> espiritus(@PathVariable Long id) {
        return ubicacionService.espiritusEn(id)
                .stream()
                .map(EspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}/mediumsSinEspiritus")
    public List<MediumResponseDTO> mediumsSinEspiritus(@PathVariable Long id) {
        return ubicacionService.mediumsSinEspiritusEn(id)
                .stream()
                .map(MediumResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }
}
