package facade;

public class HomeTheaterFacade {
    private TV tv;
    private SoundSystem sound;
    private DVDPlayer dvd;

    public HomeTheaterFacade(TV tv, SoundSystem sound, DVDPlayer dvd) {
        this.tv = tv;
        this.sound = sound;
        this.dvd = dvd;
    }

    public void watchMovie(String movie) {
        System.out.println("Persiapan untuk menonton film...");
        tv.on();
        sound.on();
        dvd.on();
        dvd.play(movie);
        System.out.println("Film siap ditonton!\n");
    }

    public void endMovie() {
        System.out.println("Mematikan sistem home theater...");
        dvd.off();
        sound.off();
        tv.off();
    }
}
