package week4;

class Ammamma{
    void chubby(){
        System.out.println("cute");

    }

}
class Amma extends Ammamma{

}
class Son extends Amma{
    void profession(){
        System.out.println("an engineer");
    }

}
public class familyEx {
    public static void main(String[] args){

        Son obj = new Son();
        obj.chubby();
        obj.profession();
    }
}
