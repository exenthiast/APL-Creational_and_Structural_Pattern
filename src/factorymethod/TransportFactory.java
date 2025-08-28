package factorymethod;

public abstract class TransportFactory {
    public abstract Transport createTransport();

    public void startDelivery() {
        Transport t = createTransport();
        t.deliver();
    }
}
