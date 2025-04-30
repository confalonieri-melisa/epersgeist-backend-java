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

    @Override
    public int energiaRecuperadaDesdeUbicacion() {
        return this.getUbicacion().energiaRecuperadaDemonio();
    }

    public void checkPuedeSerInvocadoEn(Ubicacion  ubicacion) {
        if (!ubicacion.esCompatibleConDemoniaco()) {
            throw new EspirituIncompatibleConUbicacion();
        }
    }

    @Override
    public void mover(Ubicacion ubicacion) {
        this.setUbicacion(ubicacion);
        if (!ubicacion.esCompatibleConDemoniaco()) {
            aplicarPerdidaPorUbicacion();
        }
    }

    @Override
    public void aplicarPerdidaPorUbicacion() {
        var nuevoNivelDeConexion = this.getNivelDeConexion() - 10;

        if (nuevoNivelDeConexion <= 0) {
            this.setNivelDeConexion(0);
            this.desvincularDeMedium();
        } else {
            this.setNivelDeConexion(nuevoNivelDeConexion);
        }
    }
}
