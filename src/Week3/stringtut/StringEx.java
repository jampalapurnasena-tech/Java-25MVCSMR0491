package Week3.stringtut;

/*
string is Immutable, it creates new object
2 ways to create object:
1)string literal
2)new Keyword
== check address reference.equals checks content value
 */

public class StringEx {
    public static void main(String[] args) {

        String s = "Manthan";
        s.concat("Biradar");
        String a= new String("Yashvardhan");
        System.out.println(s = a);
        System.out.println(s == a);
    }
}
