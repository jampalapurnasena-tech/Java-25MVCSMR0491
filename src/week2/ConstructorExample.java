package week2;

/*
Constructor:
1.It is a special type of method (but not a method)no return type.
2.Name should be same as class name.
3.It is used to initialize an object.
4.It is called when an object is created.
 */

class baby {
    String name;

    baby(String name) {
        this.name = name;
    }
}

public class ConstructorExample {
    public static void main(String[] args){

        baby obj= new baby("Purnasena");

        System.out.println(obj.name);
    }
}