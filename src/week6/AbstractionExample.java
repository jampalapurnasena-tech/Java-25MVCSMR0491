package week6;

abstract class Purna {
    abstract void engine();
}

class Biswa extends Purna {

    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {

        Purna obj = new Biswa();
        obj.engine();

    }
}

/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it

__________________________________________________________________________
abstract class

can have instance variables
contain constructor
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
instance & static variable
cannot create object
___________________________________________________________________________
interface

only public static final variable
no constructor
supports multiple inheritance
uses implements keyword
can have abstract & private,default,static methods
constants only
cannot create object

 */