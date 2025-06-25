package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EspirituDAO extends JpaRepository<Espiritu, Long> {

    @Query("SELECT e FROM Espiritu e WHERE TYPE(e) = Angelical AND e.medium.id = :unMediumId ORDER BY e.id DESC")
    List<Angelical> angelesConectadosA(@Param("unMediumId") Long mediumId);

    @Query("SELECT e FROM Espiritu e WHERE TYPE(e) = Demoniaco AND e.medium.id = :unMediumId ORDER BY e.id DESC")
    List<Demoniaco> demoniosConectadosA(@Param("unMediumId") Long mediumId);

    @Query("SELECT e FROM Espiritu e WHERE TYPE(e) = Demoniaco")
    Page<Espiritu> buscarEspiritusDemoniacos(Pageable pageable);

    @Query("from Espiritu e where e.ubicacion.id = :unaUbicacionId")
    List<Espiritu> espiritusEn(@Param("unaUbicacionId") Long ubicacionId);

    @Query("from Espiritu e order by e.nombre ASC")
    List<Espiritu> espiritusOrdenados();

    @Query("from Espiritu e where e.medium.id = :unMediumId")
    List<Espiritu> espiritusConectadosA(@Param("unMediumId") Long mediumId);

    @Modifying
    @Query("update Espiritu e set e.medium = null, e.nivelDeConexion = 0 where e.medium.id = :unMediumId")
    void desvincularEspiritus(@Param("unMediumId") Long mediumId);
  
    @Query("""
        SELECT e.ubicacion.id
        FROM Espiritu e
        WHERE TYPE(e.ubicacion) = Santuario
        GROUP BY e.ubicacion.id
        ORDER BY
            COUNT(CASE WHEN TYPE(e) = Demoniaco THEN 1 END) -
            COUNT(CASE WHEN TYPE(e) = Angelical THEN 1 END) DESC
    """)
    List<Long> buscarIDSantuarioCorrupto(Pageable pageable);

    @Query("""
        SELECT e.medium.id
        FROM Espiritu e
        WHERE TYPE(e) = Demoniaco
            AND e.medium IS NOT NULL
            AND e.ubicacion.id = :santuarioId
        GROUP BY e.medium.id
        ORDER BY COUNT(e) DESC
    """)
    List<Long> buscarIDMediumConMasDemonios(@Param("santuarioId") Long santuarioId, Pageable pageable);

    @Query("SELECT COUNT(e) FROM Espiritu e WHERE e.ubicacion.id = :santuarioId AND TYPE(e) = Demoniaco" )
    Long cantidadTotalDemoniosEn(@Param("santuarioId") Long santuarioId);


    @Query("SELECT COUNT(e) FROM Espiritu e WHERE TYPE(e) = Demoniaco AND e.medium IS NULL AND e.ubicacion.id = :santuarioId" )
    Long cantidadDemoniosLibresEn(@Param("santuarioId") Long ubicacionId);
           
    @Modifying
    @Query("UPDATE Espiritu e SET e.deleted = true WHERE e.id = :unEspirituId")
    void softDelete(@Param("unEspirituId") Long id);

    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM espiritu")
    void deleteAllHard();

    @Query(nativeQuery = true, value = "SELECT * FROM espiritu")
    List<Espiritu> recuperarParaSnapshot();
}