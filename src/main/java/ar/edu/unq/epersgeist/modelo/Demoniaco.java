package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.randomizador.RandomGenerator;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

@Entity
@DiscriminatorValue("Demoniaco")
public class Demoniaco extends Espiritu{

    public Demoniaco(String nombre, Ubicacion ubicacion, RandomGenerator generator) {
        super(nombre, ubicacion, generator);
    }


    public Demoniaco(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }

    public int calcularDefensa() {
        return this.getGenerator().rollDeDefensa();
    }
}
