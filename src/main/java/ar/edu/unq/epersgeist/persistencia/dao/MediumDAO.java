package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Medium;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediumDAO extends JpaRepository<Medium, Long> {

    @Query("from Medium m where m.ubicacion.id = :unaUbicacionId and m.espiritus is empty")
    List<Medium> mediumsSinEspiritusEn(@Param("unaUbicacionId") Long ubicacionId);

    @Query("from Medium m order by m.nombre ASC")
    List<Medium> mediumsOrdenados();

    @Modifying
    @Query("delete Medium m where m.id = :unMediumId")
    void borrarMedium(@Param("unMediumId") Long unMediumId);

    @Modifying
    @Query("UPDATE Medium m SET m.deleted = true WHERE m.id = :unMediumId")
    void softDelete(@Param("unMediumId") Long id);

    @Modifying
    @Query("DELETE FROM Medium")
    void deleteAllHard();

}
