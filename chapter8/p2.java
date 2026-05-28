package chapter8;

class Cellphone {

    public void Ring() {
        System.out.println("the phone is ringing");
    }

    public void vibrate() {
        System.out.println("the phone is vibrating");
    }
}

public class p2 {

    public static void main(String[] args) {
        Cellphone e1 = new Cellphone();
        e1.Ring();
        e1.vibrate();
    }
}
