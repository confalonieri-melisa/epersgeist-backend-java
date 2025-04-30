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
@DiscriminatorValue("Angelical")
public class Angelical extends Espiritu{

    public Angelical(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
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
            throw new EspirituIncompatibleConUbicacion();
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
    public void mover(Ubicacion ubicacion) {
        this.setUbicacion(ubicacion);
        if (!ubicacion.esCompatibleConAngelical()) {
            aplicarPerdidaPorUbicacion();
        }
    }

    @Override
    public void aplicarPerdidaPorUbicacion() {
        var nuevoNivelDeConexion = this.getNivelDeConexion() - 5;

        if (nuevoNivelDeConexion <= 0) {
            this.setNivelDeConexion(0);
            this.desvincularDeMedium();
        } else {
            this.setNivelDeConexion(nuevoNivelDeConexion);
        }
    }
}

