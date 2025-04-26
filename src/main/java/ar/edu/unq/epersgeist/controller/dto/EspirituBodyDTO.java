package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.*;

public record EspirituBodyDTO(String nombre, Long ubicacionID, String tipo) {

    public Espiritu aModelo(Ubicacion ubicacion) {
        TipoEspiritu tipoEnum = TipoEspiritu.desdeString(this.tipo);
        return tipoEnum.crear(this.nombre, ubicacion);
    }
}