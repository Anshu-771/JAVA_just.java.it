package chapter8;

class Square {
    private int s;

    public void setValue(int s) {
        this.s = s;
    }

    public void area() {
        System.out.println("Area of Square is : " + s * s);
    }

    public void perimeter() {
        System.out.println("Perimeter of  Square is : " + 4 * s);
    }
}

public class p3 {

    public static void main(String[] args) {
        Square s1 = new Square();
        s1.setValue(5);
        s1.area();
        s1.perimeter();
    }
}
