package ar.edu.unq.epersgeist.controller.dto.ubicacion;

import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UbicacionBodyUpdateDTO(
        @NotBlank(message = "El nombre no puede ser vacio") String nombre,
        @NotNull(message = "El flujo de energia no puede ser null") Integer flujoDeEnergia) {

    public Ubicacion aModelo(Ubicacion ubicacionOriginal) {
        ubicacionOriginal.setNombre(this.nombre);
        ubicacionOriginal.setFlujoDeEnergia(this.flujoDeEnergia);
        return ubicacionOriginal;
    }
}