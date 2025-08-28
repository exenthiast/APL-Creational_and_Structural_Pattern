package facade;

public class DVDPlayer {
    public void on() { System.out.println("DVD Player dinyalakan"); }
    public void play(String movie) { System.out.println("Memutar film: " + movie); }
    public void off() { System.out.println("DVD Player dimatikan"); }
}
