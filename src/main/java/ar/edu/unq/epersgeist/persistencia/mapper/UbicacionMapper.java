package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.modelo.Ubicacion;
import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UbicacionMapper {
    /**/
    @Mapping(target = "idSQL", source = "idSQL")
    @Mapping(target = "conexiones", ignore = true)
    UbicacionNeo toNeo(Ubicacion ubicacion, Long idSQL);
}
