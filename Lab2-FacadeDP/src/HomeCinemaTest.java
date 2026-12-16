public class HomeCinemaTest {
    public static void main(String[] args) {
        // installation: create the subsystem once
        Amplifier amp = new Amplifier();
        Light light = new Light();
        Projector projector = new Projector();
        DvdPlayer dvd = new DvdPlayer();
        PopCornMachine popCorn=new PopCornMachine(2);
 
        // wire them into the facade
        HomeCinemaFacade cinema = new HomeCinemaFacade(
                amp, light, projector, dvd,popCorn);

        // the user: ONE call to start, ONE call to stop
        cinema.watchMovie("Odessey");
//        cinema.endMovie();
    }
}
