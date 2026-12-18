
package week2;

class studentt {
    int id;
    String name;

    public studentt(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

public class StudentEx {
    public static void main(String[] args) {

        studentt obj = new studentt("Purnasena", 491);

        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}
