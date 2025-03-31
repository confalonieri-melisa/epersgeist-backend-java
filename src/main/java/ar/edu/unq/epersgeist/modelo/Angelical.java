package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Angelical")
public class Angelical extends Espiritu{
    public Angelical(String nombre, Integer nivelDeConexion, Ubicacion ubicacion) {
        super(nombre, nivelDeConexion, ubicacion);
    }

    public Angelical(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }
}
