package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.ReporteSantuarioMasCorrupto;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.modelo.exception.SantuarioCorruptoNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionDAO;
import ar.edu.unq.epersgeist.servicios.EstadisticaService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class EstadisticaServiceImpl implements EstadisticaService {
    private final EspirituDAO espirituDAO;
    private final MediumDAO mediumDAO;
    private final UbicacionDAO ubicacionDAO;

    public EstadisticaServiceImpl(EspirituDAO espirituDAO, MediumDAO mediumDAO, UbicacionDAO ubicacionDAO) {
        this.espirituDAO = espirituDAO;
        this.mediumDAO = mediumDAO;
        this.ubicacionDAO = ubicacionDAO;
    }

    @Override
    public ReporteSantuarioMasCorrupto santuarioCorrupto() {
        var santuario = this.obtenerSantuarioCorrupto();
        var medium = this.obtenerMediumConMasDemoniosEn(santuario.getId());
        var totalDemonios = espirituDAO.cantidadTotalDemoniosEn(santuario.getId());
        var totalDemoniosLibres = espirituDAO.cantidadDemoniosLibresEn(santuario.getId());

        return new ReporteSantuarioMasCorrupto(
                santuario.getNombre(), medium, totalDemonios, totalDemoniosLibres
        );
    }

    private Ubicacion obtenerSantuarioCorrupto() {
        return espirituDAO.buscarIDSantuarioCorrupto(PageRequest.of(0, 1))
                .stream().findFirst()
                .flatMap(ubicacionDAO::findById)
                .orElseThrow(SantuarioCorruptoNoEncontradoException::new);
    }

    private Medium obtenerMediumConMasDemoniosEn(Long ubicacionID) {
        return espirituDAO.buscarIDMediumConMasDemonios(ubicacionID, PageRequest.of(0, 1))
                .stream().findFirst()
                .flatMap(mediumDAO::findById)
                .orElse(null);
    }
}
