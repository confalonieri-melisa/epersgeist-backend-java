package ar.edu.unq.epersgeist.persistencia.repository.impl;

import ar.edu.unq.epersgeist.exception.MediumNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.persistencia.dao.MediumDAO;
import ar.edu.unq.epersgeist.persistencia.repository.MediumRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public class MediumRepositoryImpl implements MediumRepository {

    private final MediumDAO mediumDAO;

    public MediumRepositoryImpl(MediumDAO mediumDAO) {
        this.mediumDAO = mediumDAO;
    }

    @Override
    public Medium crear(Medium medium) {
        return mediumDAO.save(medium);
    }

    @Override
    public Optional<Medium> recuperar(Long mediumId) {
        return mediumDAO.findById(mediumId);
    }

    @Override
    public List<Medium> recuperarTodos() {
        return mediumDAO.mediumsOrdenados();
    }

    @Override
    public void actualizar(Medium medium) {
        mediumDAO.save(medium);
    }

    @Override
    public void eliminar(Medium medium) {
        mediumDAO.softDelete(medium.getId());
    }

    @Override
    public void verificarSiExisteMedium(Long id) {
        if (id == null || !mediumDAO.existsById(id)) {
            throw new MediumNoEncontradoException();
        }
    }

    @Override
    public List<Medium> mediumsEn(Long ubicacionId) {
        return mediumDAO.mediumsEn(ubicacionId);
    }

    @Override
    public List<Medium> mediumsSinEspiritusEn(Long ubicacionId) {
        return mediumDAO.mediumsSinEspiritusEn(ubicacionId);
    }
}
