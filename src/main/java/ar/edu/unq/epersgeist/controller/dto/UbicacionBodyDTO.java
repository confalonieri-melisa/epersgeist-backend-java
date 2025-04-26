package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.TipoUbicacion;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record UbicacionBodyDTO(String nombre, int flujoDeEnergia, String tipo) {

    public Ubicacion aModelo(Ubicacion ubicacion) {
        TipoUbicacion tipoEnum = TipoUbicacion.desdeString(this.tipo);
        return tipoEnum.crear(this.nombre, this.flujoDeEnergia);
    }
}