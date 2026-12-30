package week7;
interface Flyable{
    default void fly() {

    }
}
class Robo implements Flyable{
    @Override
    public void fly(){
        System.out.println("Robo can fly");
    }
}
class Pakshiraj implements Flyable{
    @Override
    public void fly(){
        System.out.println("Pakshiraj can fly");
    }
}
public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj1 = new Robo();
        Flyable obj2 = new Pakshiraj();

        obj1.fly();
        obj2.fly();
    }
}

