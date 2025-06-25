package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UbicacionDAO extends JpaRepository<Ubicacion, Long> {

    Ubicacion findByNombre(String nombre);

    @Query("from Ubicacion u order by u.nombre ASC")
    List<Ubicacion> ubicacionesOrdenadas();

    @Modifying
    @Query("""
            UPDATE Ubicacion u
            SET u.deleted = true, u.nombre = concat('deleted_', concat(u.nombre, u.id))
            WHERE u.id = :unaUbicacionId
    """)
    void softDelete(@Param("unaUbicacionId") Long id);

    @Modifying
    @Query(nativeQuery = true, value = "DELETE FROM ubicacion")
    void deleteAllHard();

    @Query(nativeQuery = true, value = "SELECT * FROM ubicacion")
    List<Ubicacion> recuperarParaSnapshot();
}