package week4;

class Father{
    int asset(){
        return 500000;
    }
}
class child extends Father{
    int asset(){
        return 600000;
    }
}
public class AssetEx {
    public static void main(String[] args){

        Father obj = new Father();
        System.out.println(obj.asset());

        child obj1 = new child();
        System.out.println(obj1.asset());
    }
}
