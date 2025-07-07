package ar.edu.unq.epersgeist.controller;

import ar.edu.unq.epersgeist.controller.dto.CorrupcionDTO;
import ar.edu.unq.epersgeist.controller.dto.realidad.RealidadParalelaDTO;
import ar.edu.unq.epersgeist.exception.EspirituNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.RealidadParalela;
import ar.edu.unq.epersgeist.servicios.EspirituService;
import ar.edu.unq.epersgeist.servicios.RealidadService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/realidadParalela")

public final class RealidadControllerREST {
    private RealidadService realidadService;
    private EspirituService espirituService;

    public RealidadControllerREST(RealidadService realidadService, EspirituService espirituService) {
        this.realidadService = realidadService;
        this.espirituService = espirituService;
    }

    @GetMapping("/{realidadId}")
    public RealidadParalelaDTO getRealidadParalelaById(@PathVariable String realidadId) {
        RealidadParalela realidad = realidadService.recuperar(realidadId);

        return RealidadParalelaDTO.desdeModelo(realidad);
    }

    @GetMapping
    public List<RealidadParalelaDTO> getAllRealidadParalela() {
        return realidadService.recuperarTodos().stream()
                .map(RealidadParalelaDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @GetMapping("/{realidadId}/corrupcion")
    public CorrupcionDTO getCalculoCorrupcion(@PathVariable String realidadId) {
        RealidadParalela realidad = realidadService.recuperar(realidadId);

        int corrupcion = realidadService.calcularCorrupcion(realidadId);
        int demoniosDominantes = realidadService.contarInfluenciaPorTipoDominante(realidadId, "Demoniaco");
        int angelesDominantes = realidadService.contarInfluenciaPorTipoDominante(realidadId, "Angelical");

        return CorrupcionDTO.desdeModelo(corrupcion, demoniosDominantes, angelesDominantes);
    }

    @PutMapping("/{realidadId}/simularDominar/{dominanteId}/{dominadoId}")
    public RealidadParalelaDTO simularDominar(@PathVariable String realidadId, @PathVariable Long dominanteId,
                                              @PathVariable Long dominadoId) {
        var espirituDominante = espirituService.recuperar(dominanteId)
                .orElseThrow(EspirituNoEncontradoException::new);
        var espirituDominado = espirituService.recuperar(dominadoId)
                .orElseThrow(EspirituNoEncontradoException::new);
        var realidad = realidadService.recuperar(realidadId);

        return RealidadParalelaDTO.desdeModelo(realidadService.simularDominar(realidad, espirituDominante, espirituDominado));
    }

    @GetMapping("/{realidadId}/lineaTemporal")
    public List<RealidadParalelaDTO> getLineaTemporal(@PathVariable String realidadId) {
        var realidad = realidadService.recuperar(realidadId);

        return realidadService.lineaTemporal(realidadId).stream()
                .map(RealidadParalelaDTO::desdeModelo)
                .collect(Collectors.toList());
    }

    @PutMapping("/{realidadId}/restaurarEstadoPrevio")
    public RealidadParalelaDTO restaurarEstadoPrevio(@PathVariable String realidadId) {
        var realidad = realidadService.recuperar(realidadId);

        return RealidadParalelaDTO.desdeModelo(realidadService.restaurarEstadoPrevio(realidadId));
    }

    @GetMapping("/{realidadId}/ultimaModificacion")
    public LocalDateTime getUltimaModificacion(@PathVariable String realidadId) {
        var realidad = realidadService.recuperar(realidadId);

        return realidadService.ultimaModificacion(realidadId);
    }

    @DeleteMapping("/{realidadId}")
    public void delete(@PathVariable String realidadId) {
        var realidad = realidadService.recuperar(realidadId);

        realidadService.eliminar(realidadId);
    }
}
