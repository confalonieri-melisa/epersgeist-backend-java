package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.randomizador.RandomGenerator;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

@Entity
@DiscriminatorValue("Angelical")
public class Angelical extends Espiritu{

    public Angelical(String nombre, Ubicacion ubicacion, RandomGenerator generator) {
        super(nombre, ubicacion, generator);
    }

    public Angelical(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }
}

