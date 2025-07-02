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
@DiscriminatorValue("Angelical")
public class Angelical extends Espiritu {

    public Angelical(String nombre, Ubicacion ubicacion, Coordenada coordenada) {
        super(nombre, ubicacion, coordenada);
    }

    public void atacarA(Demoniaco demonio) {
        int ataque = this.calcularAtaque();
        int defensa = demonio.calcularDefensa();

        if (ataque > defensa) {
            int penalizacion = this.getNivelDeConexion() / 2;
            demonio.aplicarPenalizacion(penalizacion);
        } else {
            this.aplicarPenalizacion(this.penalizacionParaAngel());
        }
    }

    public int calcularAtaque() {
        RandomSingleton randomSingleton = RandomSingleton.getInstance();
        RandomGenerator generator = randomSingleton.getGenerator();

        int ataque = generator.rollDeAtaque() + this.getNivelDeConexion();

        return Math.min(ataque, 100);
    }

    public void checkPuedeSerInvocadoEn(Ubicacion  ubicacion) {
        if (!ubicacion.esCompatibleConAngelical()) {
            throw new EspirituIncompatibleConUbicacionException();
        }
    }

    public int penalizacionParaAngel() {
        return 5;
    }

    @Override
    public int energiaRecuperadaDesdeUbicacion() {
        return this.getUbicacion().energiaRecuperadaAngel();
    }

    @Override
    public int perdidaEnergiaPorUbicacion(Ubicacion ubicacion) {
        return (!ubicacion.esCompatibleConAngelical()) ? 5 : 0;
    }

    @Override
    public boolean esAngelical() {
        return true;
    }
}