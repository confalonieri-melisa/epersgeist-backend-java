package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.exception.SnapshotNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.estadistica.ReporteSantuarioMasCorrupto;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import ar.edu.unq.epersgeist.exception.SantuarioCorruptoNoEncontradoException;
import ar.edu.unq.epersgeist.persistencia.repository.EspirituRepository;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import ar.edu.unq.epersgeist.persistencia.repository.SnapshotRepository;
import ar.edu.unq.epersgeist.persistencia.repository.UbicacionRepository;
import ar.edu.unq.epersgeist.persistencia.snapshot.Snapshot;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotMongo;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotNeo;
import ar.edu.unq.epersgeist.persistencia.snapshot.SnapshotSQL;
import ar.edu.unq.epersgeist.servicios.EstadisticaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Transactional
public class EstadisticaServiceImpl implements EstadisticaService {
    private final EspirituRepository espirituRepository;
    private final MediumRepository mediumRepository;
    private final UbicacionRepository ubicacionRepository;
    private final SnapshotRepository snapshotRepository;

    public EstadisticaServiceImpl(EspirituRepository espirituRepository, MediumRepository mediumRepository, UbicacionRepository ubicacionRepository, SnapshotRepository snapshotRepository) {
        this.espirituRepository = espirituRepository;
        this.mediumRepository = mediumRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.snapshotRepository = snapshotRepository;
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

    @Override
    public void crearSnapshot() {
        Snapshot snapshot = Snapshot.builder()
                .fecha(LocalDate.now())
                .sql(this.crearSnapshotSQL())
                .neo(this.crearSnapshotNeo())
                .mongo(this.crearSnapshotMongo())
                .build();
        snapshotRepository.crear(snapshot);
    }

    private SnapshotSQL crearSnapshotSQL() {
        var espiritus = espirituRepository.recuperarParaSnapshotSQL();
        var mediums = mediumRepository.recuperarParaSnapshotSQL();
        var ubicaciones = ubicacionRepository.recuperarParaSnapshotSQL();

        return new SnapshotSQL(espiritus, mediums, ubicaciones);
    }

    private SnapshotNeo crearSnapshotNeo() {
        var ubicaciones = ubicacionRepository.recuperarParaSnapshotNeo();

        return new SnapshotNeo(ubicaciones);
    }

    private SnapshotMongo crearSnapshotMongo() {
        var ubicaciones = ubicacionRepository.recuperarParaSnapshotMongo();
        var posicionesEspiritus = espirituRepository.recuperarParaSnapshotMongo();
        var posicionesMediums = mediumRepository.recuperarParaSnapshotMongo();

        return new SnapshotMongo(ubicaciones, posicionesEspiritus, posicionesMediums);
    }

    @Override
    public Snapshot obtenerSnapshot(LocalDate fecha) {
        return snapshotRepository.obtenerSnapshot(fecha).orElseThrow(SnapshotNoEncontradoException::new);
    }
}