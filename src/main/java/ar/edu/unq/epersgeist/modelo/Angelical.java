package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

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
