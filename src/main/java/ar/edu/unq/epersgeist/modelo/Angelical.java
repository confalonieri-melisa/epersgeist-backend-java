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

    public void atacarA(Espiritu demonio) {
        int ataque = this.calcularAtaque();
        int defensa = demonio.calcularDefensa();

        if (ataque > defensa) {
            int daño = this.nivelDeConexion / 2;
            demonio.aplicarPenalizacion(daño);
        } else {
            this.aplicarPenalizacion();
        }
    }
}

