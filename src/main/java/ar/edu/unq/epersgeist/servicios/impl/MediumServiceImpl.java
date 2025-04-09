package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Angelical;
import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.EspirituDAO;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;

import java.util.List;

public class MediumServiceImpl implements MediumService {
    private final MediumDAO mediumDAO;
    private final EspirituDAO espirituDAO;

    public MediumServiceImpl(MediumDAO mediumDAO, EspirituDAO espirituDAO) {
        this.mediumDAO = mediumDAO;
        this.espirituDAO = espirituDAO;
    }


    @Override
    public Medium crear(Medium medium) {
        return HibernateTransactionRunner.runTrx(() -> mediumDAO.crear(medium));
    }

    @Override
    public Medium recuperar(Long mediumId) {
        return HibernateTransactionRunner.runTrx(() -> this.mediumDAO.recuperar(mediumId));
    }

    @Override
    public List<Medium> recuperarTodos() {
        return HibernateTransactionRunner.runTrx(() -> this.mediumDAO.recuperarTodos());
    }

    @Override
    public void actualizar(Medium medium) {
        HibernateTransactionRunner.runTrx(() -> {
            this.mediumDAO.actualizar(medium);
            return null;
        });
    }

    @Override
    public void eliminar(Medium medium) {
        HibernateTransactionRunner.runTrx(() -> {
            mediumDAO.desvincularEspiritus(medium.getId());
            mediumDAO.eliminar(medium);
            return null;
        });
    }

    @Override
    public void eliminarTodos(){
        HibernateTransactionRunner.runTrx(() -> {
            this.mediumDAO.eliminarTodos();
            return null;
        });
    }

    @Override
    public void descansar(Long mediumId) {
        HibernateTransactionRunner.runTrx(() -> {
            Medium medium = this.mediumDAO.recuperar(mediumId);
            medium.descansar();
            this.mediumDAO.actualizar(medium);
            return null;
        });
    }

    @Override
    public Espiritu invocar(Long mediumId, Long espirituId) {
        return HibernateTransactionRunner.runTrx(() -> {
            Medium medium = mediumDAO.recuperar(mediumId);
            Espiritu espiritu = espirituDAO.recuperar(espirituId);

            medium.invocar(espiritu);
            mediumDAO.actualizar(medium);
            return espiritu;
        });
    }

    @Override
    public List<Espiritu> espiritus(Long mediumId) {
        return HibernateTransactionRunner.runTrx(() -> this.espirituDAO.espiritusConectadosA(mediumId));
    }

    @Override
    public void exorcizar(Long idMediumExorcista, Long idMediumAExorcizar) {
        HibernateTransactionRunner.runTrx(() -> {
            Medium mediumExorcista = this.mediumDAO.recuperar(idMediumExorcista);
            Medium mediumAExorcizar = this.mediumDAO.recuperar(idMediumAExorcizar);

            List<Angelical> angeles = espirituDAO.angelesConectadosA(mediumExorcista.getId());
            List<Demoniaco> demonios = espirituDAO.demoniosConectadosA(mediumAExorcizar.getId());

            mediumExorcista.exorcizar(angeles, demonios);
            mediumDAO.actualizar(mediumExorcista);
            mediumDAO.actualizar(mediumAExorcizar);
            return null;
        });
    }
}
