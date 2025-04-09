package ar.edu.unq.epersgeist.modelo.randomizador;

public class FakeRandom implements RandomGenerator{

    int rollAtaque;
    int rollDefensa;

    public FakeRandom(int rollAtaque, int rollDefensa) {
        this.rollAtaque = rollAtaque;
        this.rollDefensa = rollDefensa;
    }

    @Override
    public int rollDeAtaque() {
        return rollAtaque;
    }

    @Override
    public int rollDeDefensa() {
        return rollDefensa;
    }
}
