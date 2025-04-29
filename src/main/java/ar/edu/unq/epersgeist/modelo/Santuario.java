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
@DiscriminatorValue("Santuario")
public class Santuario extends Ubicacion {
    public Santuario(String nombre, int flujoDeEnergia) {
        super(nombre, flujoDeEnergia);
    }

    public boolean esCompatibleConEspiritu(Espiritu espiritu) {
        return espiritu.esCompatibleConSantuario();
    }
}
