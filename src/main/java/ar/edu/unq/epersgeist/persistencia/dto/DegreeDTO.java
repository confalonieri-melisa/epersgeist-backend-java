package ar.edu.unq.epersgeist.persistencia.dto;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;

public record DegreeDTO(UbicacionNeo ubiNeo, Double degree) {
    public Long getIdSQL() {
        return ubiNeo.getIdSQL();
    }
}