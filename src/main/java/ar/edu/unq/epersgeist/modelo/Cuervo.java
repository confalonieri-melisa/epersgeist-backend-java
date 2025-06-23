package ar.edu.unq.epersgeist.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

public class Cuervo {
    private String id;
    private String nombre;
    private String descripcion;

    public Cuervo(String nombre) {
        this.nombre = nombre;
        this.descripcion = "Un cuervo llamado " + nombre;
    }
}
