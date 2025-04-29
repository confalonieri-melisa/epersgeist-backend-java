package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.UbicacionBodyDTO;
import ar.edu.unq.epersgeist.controller.dto.UbicacionResponseDTO;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ubicacion")

public class UbicacionControllerREST {
    private UbicacionService ubicacionService;

    public UbicacionControllerREST(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @PostMapping
    public Ubicacion createUbicacion(@RequestBody UbicacionBodyDTO ubicacionDTO) {
        return ubicacionService.crear(ubicacionDTO.aModelo());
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

    @GetMapping("/{id}/espiritus")
    public List<EspirituResponseDTO> espiritus(@PathVariable Long id) {
        return ubicacionService.espiritusEn(id)
                .stream()
                .map(EspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }
}
