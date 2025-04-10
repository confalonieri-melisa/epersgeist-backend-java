package ar.edu.unq.epersgeist.modelo.randomizador;

import java.util.Random;

public class TrueRandom implements RandomGenerator {
    Random random = new Random();

    @Override
    public int rollDeAtaque() {
        return random.nextInt(10) + 1;
    }

    @Override
    public int rollDeDefensa() {
        return random.nextInt(100) + 1;
    }
}
