package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.servicios.MediumService;
import ar.edu.unq.epersgeist.servicios.runner.HibernateTransactionRunner;

public class MediumServiceImpl implements MediumService {
    private final MediumDAO mediumDAO;

    public MediumServiceImpl(MediumDAO mediumDAO) {
        this.mediumDAO = mediumDAO;
    }

    @Override
    public Medium crear(Medium medium) {
        return HibernateTransactionRunner.runTrx(() -> mediumDAO.crear(medium));
    }
}
