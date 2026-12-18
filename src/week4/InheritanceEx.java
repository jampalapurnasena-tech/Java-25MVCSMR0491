package week4;

class Parent{
    int height(){
        return 6;
    }
}
class Offspring extends Parent{
    int height(){
        return 7;
    }

}

public class InheritanceEx {
    public static void main(String[] args){

        Offspring obj = new Offspring();
        obj.height();

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to another class

total 5

single / multi level / hierarchal
java doesn't support Multiple an Hybrid

 */