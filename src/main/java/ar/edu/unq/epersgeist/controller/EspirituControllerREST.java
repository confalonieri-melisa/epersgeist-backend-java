package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.*;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/espiritu")

public final class EspirituControllerREST {
    private final EspirituService espirituService;
    private final UbicacionService ubicacionService;

    public EspirituControllerREST(EspirituService espirituService, UbicacionService ubicacionService) {
        this.espirituService = espirituService;
        this.ubicacionService = ubicacionService; //dsps se necesita para el body
    }

    @PostMapping
    public Espiritu createEspiritu(@RequestBody EspirituBodyDTO espirituDTO) {

        var ubicacion = ubicacionService.recuperar(espirituDTO.ubicacionID())
                .orElseThrow(() -> new NoSuchElementException("Ubicación no encontrada"));

        return espirituService.crear(espirituDTO.aModelo(ubicacion));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspirituResponseDTO> getEspirituById(@PathVariable Long id) {
        Espiritu espiritu = espirituService.recuperar(id)
                .orElseThrow(() -> new NoSuchElementException("Espiritu no encontrado"));

        return ResponseEntity.ok(EspirituResponseDTO.desdeModelo(espiritu));
    }

    @GetMapping
    public List<EspirituResponseDTO> getAllEspiritus() {
        return espirituService.recuperarTodos().stream()
                .map(EspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public void updateEspiritu(@PathVariable Long id, @RequestBody EspirituBodyUpdateDTO espirituDTO) {
        var espirituExistente = espirituService.recuperar(id)
                .orElseThrow(() -> new NoSuchElementException("Espíritu no encontrado"));
        var espirituActualizado = espirituDTO.aModelo(espirituExistente);
        espirituService.actualizar(espirituActualizado);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        espirituService.eliminar(espirituService.recuperar(id).get());
    }

}


