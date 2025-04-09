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

    public void atacarA(Demoniaco demonio) {
        int ataque = this.calcularAtaque();
        int defensa = demonio.calcularDefensa();

        if (ataque > defensa) {
            int daño = this.getNivelDeConexion() / 2;
            demonio.aplicarPenalizacion(daño);
        } else {
            this.aplicarPenalizacion(this.penalizacionParaAngel());
        }
    }

    public int calcularAtaque() {
        int ataque = this.getGenerator().rollDeAtaque() + this.getNivelDeConexion();

        return Math.max(ataque, 100);
    }

    public int penalizacionParaAngel() {
        return 5;
    }

}

