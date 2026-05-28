package chapter9;

class Cylinder {
    private int height;
    private int radius;

    // constructor

    Cylinder(int height, int radius) {
        this.height = height;
        this.radius = radius;
    }

    public void setValue(int height, int radius) {
        this.height = height;
        this.radius = radius;
    }

    public void getValue() {
        System.out.println("The Height of Cylinder is : " + height);
        System.out.println("The Radius of Cylinder is : " + radius);
    }

    public void area() {
        System.out.println("The Area is : " + 2 * Math.PI * radius * height + 2 * Math.PI * radius * radius);
    }

    public void volume() {
        System.out.println("The Volume is : " + Math.PI * radius * radius * height);
    }
}

public class p1 {
    public static void main(String[] args) {
        Cylinder c = new Cylinder(10, 5);
        // c.setValue(10, 5);
        c.getValue();
        c.area();
        c.volume();
    }
}
