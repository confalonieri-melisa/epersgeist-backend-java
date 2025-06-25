package ar.edu.unq.epersgeist.persistencia.dto;

import ar.edu.unq.epersgeist.persistencia.UbicacionNeo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter @Setter @NoArgsConstructor

public class ConexionesNeoDTO {
    private Long idSQL;
    private String nombre;
    private Integer flujoDeEnergia;
    private List<Long> conexiones;

    public ConexionesNeoDTO(UbicacionNeo ubicacion, List<Long> conexiones) {
        this.idSQL = ubicacion.getIdSQL();
        this.nombre = ubicacion.getNombre();
        this.flujoDeEnergia = ubicacion.getFlujoDeEnergia();
        this.conexiones = conexiones;
    }
}
