package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@DiscriminatorValue("Cementerio")
public class Cementerio extends Ubicacion {
    public Cementerio(String nombre, int flujoDeEnergia) {
        super(nombre, flujoDeEnergia);
    }

    public boolean esCompatibleConEspiritu(Espiritu espiritu) {
        return espiritu.esCompatibleConCementerio();
    }
}
