package factorymethod;

public class Car extends Transport {
    @Override
    public void deliver() {
        System.out.println("Mengirim barang menggunakan Mobil.");
    }
}
