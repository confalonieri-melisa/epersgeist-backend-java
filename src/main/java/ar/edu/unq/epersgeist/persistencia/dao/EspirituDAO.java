package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EspirituDAO extends JpaRepository<Espiritu, Long> {
//    List<Espiritu> espiritusConectadosA(Long mediumId);
//    List<Angelical> angelesConectadosA(Long mediumId);
//    List<Demoniaco> demoniosConectadosA(Long mediumId);
//    List<Espiritu> espiritusDemoniacos(Direccion direccion, int pagina, int cantidadPorPagina);
//    List<Espiritu> espiritusEn(Long ubicacionId);
}