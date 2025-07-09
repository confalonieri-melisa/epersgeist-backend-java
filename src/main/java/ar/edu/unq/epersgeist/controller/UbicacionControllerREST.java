package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.*;
import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.MediumResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.SimpleUbicacionResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.UbicacionBodyDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.UbicacionBodyUpdateDTO;
import ar.edu.unq.epersgeist.controller.dto.ubicacion.UbicacionResponseDTO;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ubicacion")
@CrossOrigin(origins = "http://localhost:5173")
public final class UbicacionControllerREST {
    private final UbicacionService ubicacionService;

    public UbicacionControllerREST(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UbicacionResponseDTO createUbicacion(@RequestBody @Valid UbicacionBodyDTO ubicacionDTO) {
        var ubicacion = ubicacionService.crear(ubicacionDTO.aModelo());
        return UbicacionResponseDTO.desdeModelo(ubicacion);
    }

    @GetMapping("/{id}")
    public UbicacionResponseDTO getUbicacionById(@PathVariable Long id) {
        Ubicacion ubicacion = ubicacionService.recuperar(id)
                .orElseThrow(UbicacionNoEncontradaException::new);

        return UbicacionResponseDTO.desdeModelo(ubicacion);
    }

    @GetMapping
    public List<SimpleUbicacionResponseDTO> getAllUbicaciones() {
        return ubicacionService.recuperarTodos().stream()
                .map(SimpleUbicacionResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        var ubicacion = ubicacionService.recuperar(id)
                .orElseThrow(UbicacionNoEncontradaException::new);
        ubicacionService.eliminar(ubicacion);
    }

    @PutMapping("/{id}")
    public void updateUbicacion(@PathVariable Long id, @RequestBody @Valid UbicacionBodyUpdateDTO ubicacionDTO) {
        var ubicacionExistente = ubicacionService.recuperar(id)
                .orElseThrow(UbicacionNoEncontradaException::new);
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

    @PutMapping("/{idOrigen}/conectar/{idDestino}")
    public void conectar(@PathVariable Long idOrigen, @PathVariable Long idDestino) {
        ubicacionService.conectar(idOrigen, idDestino);
    }

    @GetMapping("/{idOrigen}/estanConectadas/{idDestino}")
    public boolean estanConectadas(@PathVariable Long idOrigen, @PathVariable Long idDestino) {
        return ubicacionService.estanConectadas(idOrigen, idDestino);
    }

    @GetMapping("/sobrecargadas/{umbralDeEnergia}")
    public List<UbicacionResponseDTO> ubicacionesSobrecargadas(@PathVariable int umbralDeEnergia) {
        return ubicacionService.ubicacionesSobrecargadas(umbralDeEnergia)
                .stream()
                .map(UbicacionResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @GetMapping("/caminomascorto/{idOrigen}/{idDestino}")
    public List<UbicacionResponseDTO> caminoMasCorto(@PathVariable Long idOrigen, @PathVariable Long idDestino) {
        return ubicacionService.caminoMasCorto(idOrigen, idDestino)
                .stream()
                .map(UbicacionResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @GetMapping("/closenessOf")
    public List<ClosenessResultResponseDTO> closenessOf(@RequestParam List<Long> ids) {
        return ubicacionService.closenessOf(ids)
                .stream()
                .map(ClosenessResultResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @GetMapping("/degreeOf")
    public List<DegreeResultResponseDTO> degreeOf(@RequestParam List<Long> ids) {
        return ubicacionService.degreeOf(ids)
                .stream()
                .map(DegreeResultResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }
}