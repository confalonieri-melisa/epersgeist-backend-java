package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.Angelical;
import ar.edu.unq.epersgeist.modelo.Demoniaco;
import ar.edu.unq.epersgeist.modelo.Espiritu;
import ar.edu.unq.epersgeist.modelo.Ubicacion;

public record EspirituBodyDTO(String nombre, Long ubicacionID, String tipo) {

    public Espiritu aModelo(Ubicacion ubicacion) {
        return switch (this.tipo.toLowerCase()) {
            case "angelical" -> new Angelical(this.nombre, ubicacion);
            case "demoniaco" -> new Demoniaco(this.nombre, ubicacion);
            default -> throw new IllegalArgumentException("Tipo incorrecto");
        };
    }

    // nota para dsp: recibe la ubicacion desde el controller, quien delega al service para que la encuentre por id ?
}