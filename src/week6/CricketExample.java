package week6;

abstract class Gill {
    abstract void helicopterShot();

    void drive() {
        System.out.println("i know drive");
    }
}

class Dhoni extends Gill {
    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShot");
    }
}

public class CricketExample {
    public static void main(String[] args) {

        Gill obj = new Dhoni();
        obj.helicopterShot();
        obj.drive();

    }
}