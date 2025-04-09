package ar.edu.unq.epersgeist.modelo.randomizador;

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

    public void setFakeRandom(int rollAtaque, int rollDefensa) {
        this.generator = new FakeRandom(rollAtaque, rollDefensa);
    }

    public RandomGenerator getGenerator() {
        return generator;
    }
}
