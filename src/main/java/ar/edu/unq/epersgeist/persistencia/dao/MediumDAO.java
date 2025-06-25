package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.medium.Medium;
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

    @Query("from Medium m where m.ubicacion.id = :unaUbicacionId")
    List<Medium> mediumsEn(@Param("unaUbicacionId") Long ubicacionId);

    @Modifying
    @Query("UPDATE Medium m SET m.deleted = true WHERE m.id = :unMediumId")
    void softDelete(@Param("unMediumId") Long id);

    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM medium")
    void deleteAllHard();

    @Query(nativeQuery = true, value = "SELECT * FROM medium")
    List<Medium> recuperarParaSnapshot();
}