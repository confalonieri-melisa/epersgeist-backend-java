package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Demoniaco")
public class Demoniaco extends Espiritu{
    public Demoniaco(String nombre, Integer nivelDeConexion, Ubicacion ubicacion) {
        super(nombre, nivelDeConexion, ubicacion);
    }

    public Demoniaco(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }
}
