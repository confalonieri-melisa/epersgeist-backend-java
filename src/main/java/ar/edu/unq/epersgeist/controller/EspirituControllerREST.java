package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.*;
import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituBodyDTO;
import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituBodyUpdateDTO;
import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.espiritu.SimpleEspirituResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.medium.MediumResponseDTO;
import ar.edu.unq.epersgeist.controller.dto.realidad.RealidadParalelaDTO;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.exception.UbicacionNoEncontradaException;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.UbicacionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/espiritu")
@CrossOrigin(origins = "http://localhost:5173")
public final class EspirituControllerREST {
    private final EspirituService espirituService;
    private final UbicacionService ubicacionService;
    private final MediumService mediumService;

    public EspirituControllerREST(EspirituService espirituService, UbicacionService ubicacionService, MediumService mediumService) {
        this.espirituService = espirituService;
        this.ubicacionService = ubicacionService;
        this.mediumService = mediumService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EspirituResponseDTO createEspiritu(@RequestBody @Valid EspirituBodyDTO espirituDTO) {
        var ubicacion = ubicacionService.recuperar(espirituDTO.ubicacionID())
                .orElseThrow(UbicacionNoEncontradaException::new);

        var espiritu = espirituService.crear(espirituDTO.aModelo(ubicacion));

        return EspirituResponseDTO.desdeModelo(espiritu);
    }

    @GetMapping("/{id}")
    public EspirituResponseDTO getEspirituById(@PathVariable Long id) {
        Espiritu espiritu = espirituService.recuperar(id)
                .orElseThrow(EspirituNoEncontradoException::new);

        return EspirituResponseDTO.desdeModelo(espiritu);
    }

    @GetMapping
    public List<SimpleEspirituResponseDTO> getAllEspiritus() {
        return espirituService.recuperarTodos().stream()
                .map(SimpleEspirituResponseDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public void updateEspiritu(@PathVariable Long id, @RequestBody @Valid EspirituBodyUpdateDTO espirituDTO) {
        var espirituExistente = espirituService.recuperar(id)
                .orElseThrow(EspirituNoEncontradoException::new);
        var espirituActualizado = espirituDTO.aModelo(espirituExistente);
        espirituService.actualizar(espirituActualizado);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        var espiritu = espirituService.recuperar(id)
                .orElseThrow(EspirituNoEncontradoException::new);
        espirituService.eliminar(espiritu);
    }

    @PutMapping("/{idEspiritu}/conectar/{idMedium}")
    public MediumResponseDTO conectar(@PathVariable Long idEspiritu, @PathVariable Long idMedium) {
        Medium medium = mediumService.recuperar(idMedium)
                .orElseThrow(MediumNoEncontradoException::new);

        espirituService.conectar(idEspiritu, medium);

        return MediumResponseDTO.desdeModelo(medium);
    }

    @PutMapping("/{idEspirituDominante}/dominar/{idEspirituDominado}")
    public RealidadParalelaDTO dominar(@PathVariable Long idEspirituDominante, @PathVariable Long idEspirituDominado) {
        var realidad = espirituService.dominar(idEspirituDominante, idEspirituDominado);

        return RealidadParalelaDTO.desdeModelo(realidad);
    }

    @GetMapping("/espiritusDemoniacos")
    public PageDTO getEspiritusDemoniacos(@RequestParam(name = "dir", defaultValue = "ASC") String dir,
                                          @RequestParam(name = "page", defaultValue = "1") Integer page,
                                          @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {

        var pagina = espirituService.espiritusDemoniacos(Sort.Direction.fromString(dir), page, pageSize);
        return PageDTO.desdeModelo(pagina);
    }
}