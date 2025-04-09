package ar.edu.unq.epersgeist.modelo.randomizador;

import java.util.List;

public class RandomSingleton {
    private static RandomSingleton instance;
    private RandomGenerator generator;

    private RandomSingleton() {
        this.generator = new TrueRandom();
    }

    public static RandomSingleton getInstance() {
        if (instance == null) {
            instance = new RandomSingleton();
        }
        return instance;
    }

    public void setFakeRandom(List<Integer> rollAtaque, List<Integer> rollDefensa) {
        this.generator = new FakeRandom(rollAtaque, rollDefensa);
    }

    public RandomGenerator getGenerator() {
        return generator;
    }
}
