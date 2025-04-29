package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.TipoUbicacion;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record UbicacionBodyDTO(String nombre, int flujoDeEnergia, String tipo) {

    public Ubicacion aModelo() {
        TipoUbicacion tipoEnum = TipoUbicacion.desdeString(this.tipo);
        return tipoEnum.crear(this.nombre, this.flujoDeEnergia);
    }

    public Ubicacion aModeloActualizado(Ubicacion ubicacionOriginal) {
        ubicacionOriginal.setNombre(this.nombre);
        ubicacionOriginal.setFlujoDeEnergia(this.flujoDeEnergia);
        return ubicacionOriginal;
    }
}