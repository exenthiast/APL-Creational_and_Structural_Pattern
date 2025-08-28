package factorymethod;

public class FactoryMethodExample {
    public static void main(String[] args) {
        TransportFactory carFactory = new CarFactory();
        TransportFactory motorFactory = new MotorcycleFactory();
        TransportFactory bikeFactory = new BicycleFactory();

        carFactory.startDelivery();
        motorFactory.startDelivery();
        bikeFactory.startDelivery();
    }
}
