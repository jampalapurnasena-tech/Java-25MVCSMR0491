package week2;

class student{
    int roll_no=25;
    int age= 20;


    void study(){
        System.out.println("student is studying");
    }


    void display(){
        System.out.println("student is " +age+ "years old");
        System.out.println("student roll number is " + roll_no);
    }
}
public class obj_class {
    public static void main(String[]arg){

        student obj = new student() ;
        obj.study();
        obj.display();


    }

}
