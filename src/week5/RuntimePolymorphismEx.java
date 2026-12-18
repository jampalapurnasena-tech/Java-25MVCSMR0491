package week5;

class Parent{
    void prize(){
        System.out.println("Parent won");
    }
}
class Offspring extends Parent{
    void jumka(){
        System.out.println("lakme jumka");
    }
    void prize(){
        System.out.println("Offspring won");
    }

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        Parent obj1 = new Parent();
//        Offspring obj2 = new Offspring();

        Parent obj = new Offspring();
        obj.prize();
        Offspring obj2 = new Offspring();
        obj2.jumka();
    }
}

/*
Parent obj = new Offspring();
reference       actual output
 */