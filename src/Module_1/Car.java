package Module_1;

public final class Car {
    private final String carName;
    private final Engine engine;

    public Car(String carName, Engine engine) {
        this.carName = carName;
        this.engine = engine;
    }

    public String getCarName() {
        return carName;
    }

    public Engine getEngine() {
        return engine;
    }
}

