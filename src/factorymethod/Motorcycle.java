package factorymethod;

public class Motorcycle extends Transport {
    @Override
    public void deliver() {
        System.out.println("Mengirim barang menggunakan Motor.");
    }
}
