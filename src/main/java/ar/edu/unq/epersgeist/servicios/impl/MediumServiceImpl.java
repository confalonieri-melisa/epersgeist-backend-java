package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Angelical;
import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MediumServiceImpl implements MediumService {
    private final MediumDAO mediumDAO;
    private final EspirituDAO espirituDAO;

    public MediumServiceImpl(MediumDAO mediumDAO, EspirituDAO espirituDAO) {
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
    }

    @Override
    public Medium crear(Medium medium) {
        return this.mediumDAO.save(medium);
    }

    @Override
    public Optional<Medium> recuperar(Long mediumId) {
        return this.mediumDAO.findById(mediumId);
    }

    @Override
    public List<Medium> recuperarTodos() {
        return this.mediumDAO.findAll());
    }

    @Override
    public void eliminar(Medium medium) {
        this.mediumDAO.desvincularEspiritus(medium.getId());
        this.mediumDAO.delete(medium);
    }

//    @Override
//    public void descansar(Long mediumId) {
//        HibernateTransactionRunner.runTrx(() -> {
//            Medium medium = this.mediumDAO.recuperar(mediumId);
//            medium.descansar();
//            this.mediumDAO.actualizar(medium);
//            return null;
//        });
//    }
//
//    @Override
//    public Espiritu invocar(Long mediumId, Long espirituId) {
//        return HibernateTransactionRunner.runTrx(() -> {
//            Medium medium = mediumDAO.recuperar(mediumId);
//            Espiritu espiritu = espirituDAO.recuperar(espirituId);
//
//            medium.invocar(espiritu);
//            mediumDAO.actualizar(medium);
//            return espiritu;
//        });
//    }
//
//    @Override
//    public List<Espiritu> espiritus(Long mediumId) {
//        return HibernateTransactionRunner.runTrx(() -> this.espirituDAO.espiritusConectadosA(mediumId));
//    }
//
//    @Override
//    public void exorcizar(Long idMediumExorcista, Long idMediumAExorcizar) {
//        HibernateTransactionRunner.runTrx(() -> {
//            Medium mediumExorcista = this.mediumDAO.recuperar(idMediumExorcista);
//            Medium mediumAExorcizar = this.mediumDAO.recuperar(idMediumAExorcizar);
//
//            List<Angelical> angeles = espirituDAO.angelesConectadosA(idMediumExorcista);
//            List<Demoniaco> demonios = espirituDAO.demoniosConectadosA(idMediumAExorcizar);
//
//            mediumExorcista.exorcizar(angeles, demonios);
//            mediumDAO.actualizar(mediumExorcista);
//            mediumDAO.actualizar(mediumAExorcizar);
//            return null;
//        });
//    }
}
