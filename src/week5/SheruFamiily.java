package week5;

class Sherni{
    void eatingGame(){
        System.out.println("Sherni won");
    }
}
class PuliBida extends Sherni{
    void eatingGame(){
        System.out.println("PuliBida won");
    }
}
class ChinnaBida extends PuliBida{
    void eatingGame(){
        System.out.println("ChinnaBida won");
    }
    void ludoGame(){
        System.out.println("ChinnaBida won");
    }
}
public class SheruFamiily {
    public static void main(String[] args) {
        Sherni obj = new PuliBida();
        obj.eatingGame();


    }
}