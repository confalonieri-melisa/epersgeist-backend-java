package ar.edu.unq.epersgeist.persistencia;

public record DegreeDTO(UbicacionNeo ubiNeo, Double degree) {
    public Long getIdSQL() {
        return ubiNeo.getIdSQL();
    }
}