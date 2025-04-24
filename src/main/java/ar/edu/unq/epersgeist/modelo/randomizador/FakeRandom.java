package ar.edu.unq.epersgeist.modelo.randomizador;

import java.util.ArrayList;
import java.util.List;

public class FakeRandom implements RandomGenerator{

    private List<Integer> ataques = new ArrayList<Integer>();
    private List<Integer> defensas = new ArrayList<Integer>();
    private int indiceAtaque = 0;
    private int indiceDefensa = 0;

    public FakeRandom(List<Integer> rollAtaque, List<Integer> rollDefensa) {
        this.ataques = rollAtaque;
        this.defensas = rollDefensa;
    }

    @Override
    public int rollDeAtaque() {
        int rollAtaque = ataques.get(indiceAtaque % ataques.size());
        indiceAtaque++;
        return rollAtaque;
    }

    @Override
    public int rollDeDefensa() {
        int rollDefensa = defensas.get(indiceDefensa % defensas.size());
        indiceDefensa++;
        return rollDefensa;
    }
}
