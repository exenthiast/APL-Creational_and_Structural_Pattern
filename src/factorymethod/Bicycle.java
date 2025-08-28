package factorymethod;

public class Bicycle extends Transport {
    @Override
    public void deliver() {
        System.out.println("Mengirim barang menggunakan Sepeda.");
    }
}
