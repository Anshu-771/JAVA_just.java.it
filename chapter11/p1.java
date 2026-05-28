package chapter11;

public class p1 {
    public static void main(String[] args) {
        FountainPen p1 = new FountainPen();
        p1.write();
        p1.refill();
        p1.changeNib();
    }
}

abstract class Pen {
    abstract void write();

    abstract void refill();
}

class FountainPen extends Pen {

    void write() {
        System.out.println("Fountain Pen is Writing");
    }

    void refill() {
        System.out.println("Fountain Pen is Refilling");
    }

    void changeNib() {
        System.out.println("Fountain Pen is Changing Nib");
    }

}
