package ar.edu.unq.epersgeist.modelo.espiritu;

import ar.edu.unq.epersgeist.exception.EspirituIncompatibleConUbicacionException;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomGenerator;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomSingleton;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

@Entity
@DiscriminatorValue("Demoniaco")
public class Demoniaco extends Espiritu {

    public Demoniaco(String nombre, Ubicacion ubicacion, Coordenada coordenada) {
        super(nombre, ubicacion, coordenada);
    }

    public int calcularDefensa() {
        RandomSingleton randomSingleton = RandomSingleton.getInstance();
        RandomGenerator generator = randomSingleton.getGenerator();

        return generator.rollDeDefensa();
    }

    @Override
    public int energiaRecuperadaDesdeUbicacion() {
        return this.getUbicacion().energiaRecuperadaDemonio();
    }

    public void checkPuedeSerInvocadoEn(Ubicacion  ubicacion) {
        if (!ubicacion.esCompatibleConDemoniaco()) {
            throw new EspirituIncompatibleConUbicacionException();
        }
    }

    @Override
    public int perdidaEnergiaPorUbicacion(Ubicacion ubicacion) {
        return (!ubicacion.esCompatibleConDemoniaco()) ? 10 : 0;
    }

    @Override
    public boolean esAngelical() {
        return false;
    }
}