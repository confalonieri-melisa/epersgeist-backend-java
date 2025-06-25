package ar.edu.unq.epersgeist.persistencia.dto;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;

public record ClosenessDTO(UbicacionNeo ubiNeo, Double closeness) {
    public Long getIdSQL() {
        return ubiNeo.getIdSQL();
    }
}