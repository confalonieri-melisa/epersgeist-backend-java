package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface EspirituDAO extends JpaRepository<Espiritu, Long> {
//    List<Espiritu> espiritusConectadosA(Long mediumId);
//    List<Angelical> angelesConectadosA(Long mediumId);
//    List<Demoniaco> demoniosConectadosA(Long mediumId);
//    List<Espiritu> espiritusEn(Long ubicacionId);
    @Query("SELECT e FROM Espiritu e WHERE TYPE(e) = Demoniaco")
    Page<Espiritu> buscarEspiritusDemoniacos(Pageable pageable);

}