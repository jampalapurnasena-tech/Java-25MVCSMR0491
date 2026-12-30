package week6;

abstract class EdhoCinema {
    abstract void avatarTechnology();
}

class Avatar extends EdhoCinema {

    @Override
    void avatarTechnology() {
        System.out.println("i know avatarTechnology");
    }
}

public class CinemaExample {
    public static void main(String[] args) {

        EdhoCinema obj = new Avatar();
        obj.avatarTechnology();

    }
}