package week2;

class chatbhandhar{
    int puri;
    int chat;

    void chatmaking(){
        System.out.println(chat);
    }
    void purimaking(){
        System.out.println(puri);
    }
}

public class panipuriexample {


    public static void main (String[] arg){
        chatbhandhar obj = new chatbhandhar();
        obj.puri=10;
        obj.chat=20;

        obj.chatmaking();
        obj.purimaking();
    }
}
