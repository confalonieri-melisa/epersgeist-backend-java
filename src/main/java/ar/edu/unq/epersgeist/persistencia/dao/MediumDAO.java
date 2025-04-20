package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Medium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediumDAO extends JpaRepository<Medium, Long> {

    @Query(
            "from Medium m where m.ubicacion.id = :unaUbicacionId and m.espiritus is empty"
    )
    List<Medium> mediumsSinEspiritusEn(@Param("unaUbicacionId") Long ubicacionId);

    @Modifying
    @Query(
            "update Espiritu e set e.medium = null where e.medium.id = :mediumId"
    )
    void desvincularEspiritus(@Param("mediumId") Long mediumId);

    @Query(
            "from Medium m order by m.nombre ASC"
    )
    List<Medium> mediumsOrdenados();
}
