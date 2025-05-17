package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.ReporteSantuarioMasCorrupto;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.exception.SantuarioCorruptoNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.servicios.EstadisticaService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class EstadisticaServiceImpl implements EstadisticaService {
    private final EspirituRepository espirituRepository;
    private final MediumRepository mediumRepository;
    private final UbicacionRepository ubicacionRepository;

    public EstadisticaServiceImpl(EspirituRepository espirituRepository, MediumRepository mediumRepository, UbicacionRepository ubicacionRepository) {
        this.espirituRepository = espirituRepository;
        this.mediumRepository = mediumRepository;
        this.ubicacionRepository = ubicacionRepository;
    }

    @Override
    public ReporteSantuarioMasCorrupto santuarioCorrupto() {
        var santuario = this.obtenerSantuarioCorrupto();
        var medium = this.obtenerMediumConMasDemoniosEn(santuario.getId());
        var totalDemonios = espirituRepository.cantidadTotalDemoniosEn(santuario.getId());
        var totalDemoniosLibres = espirituRepository.cantidadDemoniosLibresEn(santuario.getId());

        return new ReporteSantuarioMasCorrupto(
                santuario.getNombre(), medium, totalDemonios, totalDemoniosLibres
        );
    }

    private Ubicacion obtenerSantuarioCorrupto() {
        return espirituRepository.buscarIDSantuarioCorrupto()
                .stream().findFirst()
                .flatMap(ubicacionRepository::recuperar)
                .orElseThrow(SantuarioCorruptoNoEncontradoException::new);
    }

    private Medium obtenerMediumConMasDemoniosEn(Long ubicacionID) {
        return espirituRepository.buscarIDMediumConMasDemonios(ubicacionID)
                .stream().findFirst()
                .flatMap(mediumRepository::recuperar)
                .orElse(null);
    }
}
