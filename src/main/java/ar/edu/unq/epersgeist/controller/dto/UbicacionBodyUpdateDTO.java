package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record UbicacionBodyUpdateDTO(String nombre, int flujoDeEnergia) {

    public Ubicacion aModelo(Ubicacion ubicacionOriginal) {
        ubicacionOriginal.setNombre(this.nombre);
        ubicacionOriginal.setFlujoDeEnergia(this.flujoDeEnergia);
        return ubicacionOriginal;
    }
}