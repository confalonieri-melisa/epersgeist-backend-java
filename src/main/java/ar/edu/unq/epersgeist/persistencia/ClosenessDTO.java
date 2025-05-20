package ar.edu.unq.epersgeist.persistencia;

public record ClosenessDTO(UbicacionNeo ubiNeo, Double closeness) {
    public Long getIdSQL() {
        return ubiNeo.getIdSQL();
    }
}