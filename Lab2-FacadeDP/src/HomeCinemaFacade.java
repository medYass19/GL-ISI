public class HomeCinemaFacade {
    // references to the subsystem objects (associations)
    private Amplifier amp;
    private Light light;
    private Projector projector;
    private DvdPlayer dvd;
    private PopCornMachine popCorn;

    /**
     * The subsystem objects are created elsewhere and
     * given to the facade (UML: aggregation).
     */
    public HomeCinemaFacade(Amplifier amp, Light light,
                            Projector projector,
                            DvdPlayer dvd,PopCornMachine popCorn) {
        this.amp = amp;
        this.light = light;
        this.projector = projector;
        this.popCorn=popCorn;
        this.dvd = dvd;
    }
    public void watchMovie(String title) {
        System.out.println(">>> watchMovie(\"" + title + "\")");
        amp.turnOn();                 // 1. amplifier
        amp.setVolume(7);
        light.dim(10);                // 2. lights
        projector.turnOn();           // 3. projector
        projector.wideScreenMode();
        dvd.turnOn();                 // 4. DVD player
        dvd.playFilm(title);
        popCorn.Order(" Salted Caramel ");

    }

    /** Reverse order to switch everything off. */
    public void endMovie() {
        System.out.println(">>> endMovie()");
        dvd.stop();
        dvd.turnOff();
        projector.turnOff();
        light.turnOn();
        amp.turnOff();
    }
}