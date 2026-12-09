package Module_1;

public class Main {
    public static void main(String[] args) {
        Engine toyotaEngine = new Engine(250 );
        Car toyota = new Car("Toyota", toyotaEngine);


        System.out.println( toyota.getCarName() + " имеет " + toyota.getEngine().getPower() + " лошадок!" );

        toyotaEngine.setPower( 366 );

        System.out.println( toyota.getCarName() + " после доработки впуска имеет " + toyota.getEngine().getPower() + " лошадок!" );

    }
}
