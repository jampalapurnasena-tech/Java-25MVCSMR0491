package week4;

class Student{
    private int sid;
    private String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0){
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class EncapsulationEx {
    public static void main(String[] args){

    }
}
/*
Encapsulation
Binding data & methods together in an single entity
(to protect data through methods)

keep variables private,
access variables through methods(which are public)
 */