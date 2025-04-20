package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EspirituDAO extends JpaRepository<Espiritu, Long> {
//     List<Espiritu> espiritusConectadosA(Long mediumId);
//    List<Angelical> angelesConectadosA(Long mediumId);
//    List<Demoniaco> demoniosConectadosA(Long mediumId);
//    List<Espiritu> espiritusDemoniacos(Direccion direccion, int pagina, int cantidadPorPagina);

    @Query(
            "from Espiritu e where e.ubicacion.id = :unaUbicacionId"
    )
    List<Espiritu> espiritusEn(@Param("unaUbicacionId") Long ubicacionId);

    @Query(
            "from Espiritu e order by e.nombre ASC"
    )
    List<Espiritu> espiritusOrdenados();

    @Query(
            "from Espiritu e where e.medium.id = :unMediumId"
    )
    List<Espiritu> espiritusConectadosA(@Param("unMediumId") Long mediumId);


}