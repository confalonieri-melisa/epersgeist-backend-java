package ar.edu.unq.epersgeist.modelo;

import lombok.Getter;

@Getter
public enum Direccion {
    ASCENDENTE ("ASC"),
    DESCENDENTE ("DESC");
    private String orden;

    Direccion(String orden) {
       this.orden = orden;
    }
}
