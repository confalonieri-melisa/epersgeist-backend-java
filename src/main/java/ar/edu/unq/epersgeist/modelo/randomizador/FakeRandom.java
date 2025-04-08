package ar.edu.unq.epersgeist.modelo.randomizador;

public class FakeRandom implements RandomGenerator{

    int roll;

    public FakeRandom(int roll) {
        this.roll = roll;
    }

    @Override
    public int rollDeAtaque() {
        return roll;
    }

    @Override
    public int rollDeDefensa() {
        return roll;
    }
}
