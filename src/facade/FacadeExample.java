package facade;

public class FacadeExample {
    public static void main(String[] args) {
        TV tv = new TV();
        SoundSystem sound = new SoundSystem();
        DVDPlayer dvd = new DVDPlayer();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, sound, dvd);

        homeTheater.watchMovie("Inception");
        homeTheater.endMovie();
    }
}
