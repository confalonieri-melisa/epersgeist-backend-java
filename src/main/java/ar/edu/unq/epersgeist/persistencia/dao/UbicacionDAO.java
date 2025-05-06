package ar.edu.unq.epersgeist.persistencia.dao;

import ar.edu.unq.epersgeist.modelo.Medium;
import ar.edu.unq.epersgeist.modelo.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface UbicacionDAO extends JpaRepository<Ubicacion, Long> {

    Ubicacion findByNombre(String nombre);

    @Query("from Ubicacion u order by u.nombre ASC")
    List<Ubicacion> ubicacionesOrdenadas();
}


