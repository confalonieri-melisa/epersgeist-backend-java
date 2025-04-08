package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Espiritu;

import java.util.List;

public interface EspirituDAO {
    Espiritu crear(Espiritu espiritu);
    Espiritu recuperar(Long espirituId);
    List<Espiritu> recuperarTodos();
    void actualizar(Espiritu espiritu);
    void eliminar(Espiritu espiritu);
    void eliminarTodos();
    List<Espiritu> espiritusConectadosA(Long mediumId);
    List<Espiritu> angelesConectadosA(Long mediumId);
    List<Espiritu> demoniosConectadosA(Long mediumId);
}