package ar.edu.unq.epersgeist.servicios;

public interface DataService {
    Long crear100UbicacionesSQL();
    void crear100UbicacionesYConectarlasNEO(Long idInicial);
    void conectar100ubicacionesA10UbicacionesAleatorias(Long idInicial);
}
