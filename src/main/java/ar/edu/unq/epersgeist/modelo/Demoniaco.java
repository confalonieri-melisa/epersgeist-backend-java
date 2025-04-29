package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.EspirituIncompatibleConUbicacion;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomGenerator;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomSingleton;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

@Entity
@DiscriminatorValue("Demoniaco")
public class Demoniaco extends Espiritu{

    public Demoniaco(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }

    public int calcularDefensa() {
        RandomSingleton randomSingleton = RandomSingleton.getInstance();
        RandomGenerator generator = randomSingleton.getGenerator();

        return generator.rollDeDefensa();
    }

    public void checkPuedeSerInvocadoEn(Ubicacion ubicacion) {
        if (!ubicacion.esCompatibleConEspiritu(this)) {
            throw new EspirituIncompatibleConUbicacion();
        }
    }

    public boolean esCompatibleConCementerio() {
        return true;
    }

    public boolean esCompatibleConSantuario() {
        return false;
    }
}
